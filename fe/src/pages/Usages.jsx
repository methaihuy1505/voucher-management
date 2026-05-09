// src/pages/Usages.jsx
import { useState, useEffect } from 'react';
import { Play, X } from 'lucide-react';
import toast from 'react-hot-toast';
import api from '../utils/api';

export default function Usages() {
    const [usages, setUsages] = useState([]);
    const [users, setUsers] = useState([]);
    const [vouchers, setVouchers] = useState([]);
    const [showModal, setShowModal] = useState(false);
    const [formData, setFormData] = useState({ userId: '', voucherId: '' });

    const loadData = () => {
        Promise.all([
            api.get('/voucher-usages'),
            api.get('/users'),
            api.get('/vouchers')
        ])
        .then(([resUsages, resUsers, resVouchers]) => {
            if (resUsages.success) setUsages(resUsages.data);
            if (resUsers.success) setUsers(resUsers.data);
            if (resVouchers.success) {
                setVouchers(resVouchers.data);
            }
        })
        .catch(err => console.error(err));
    };

    useEffect(() => {
        loadData();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const res = await api.post('/voucher-usages', {
                user_id: Number(formData.userId),
                voucher_id: Number(formData.voucherId)
            });
            if (res.success) {
                toast.success('Sử dụng voucher thành công!');
                setShowModal(false);
                setFormData({ userId: '', voucherId: '' });
                loadData(); 
            }
        } catch (err) {
            toast.error('Có lỗi xảy ra khi sử dụng voucher!');
            console.error(err);
        }
    };

    const formatDate = (dateStr) => {
        if (!dateStr) return '';
        return new Date(dateStr).toLocaleString('vi-VN');
    };

    const getUserName = (id) => {
        const user = users.find(u => u.id === id);
        return user ? user.fullName : `ID: ${id}`;
    };

    const getVoucherCode = (id) => {
        const voucher = vouchers.find(v => v.id === id);
        return voucher ? voucher.code : `ID: ${id}`;
    };

    return (
        <div className="bg-white rounded-lg shadow p-6">
            <div className="flex justify-between items-center mb-6">
                <h1 className="text-2xl font-bold text-gray-800">Lịch sử cấp/sử dụng Voucher</h1>
                <button onClick={() => setShowModal(true)} className="bg-green-600 text-white px-4 py-2 rounded-lg flex items-center gap-2 hover:bg-green-700">
                    <Play size={20} /> Sử dụng Voucher
                </button>
            </div>

            <table className="w-full text-left border-collapse">
                <thead>
                    <tr className="bg-gray-50 border-b">
                        <th className="p-4 font-semibold text-gray-600">ID GD</th>
                        <th className="p-4 font-semibold text-gray-600">Người dùng</th>
                        <th className="p-4 font-semibold text-gray-600">Mã Voucher</th>
                        <th className="p-4 font-semibold text-gray-600">Thời gian sử dụng</th>
                    </tr>
                </thead>
                <tbody>
                    {usages.map((u) => (
                        <tr key={u.id} className="border-b hover:bg-gray-50">
                            <td className="p-4 text-gray-500">#{u.id}</td>
                            
                            <td className="p-4 font-medium">{getUserName(u.user_id)}</td>
                            <td className="p-4 font-bold text-blue-600">{getVoucherCode(u.voucher_id)}</td>
                            
                            <td className="p-4">{formatDate(u.usedAt)}</td>
                        </tr>
                    ))}
                    {usages.length === 0 && <tr><td colSpan="4" className="text-center p-4">Chưa có lịch sử sử dụng</td></tr>}
                </tbody>
            </table>

            {showModal && (
                <div className="fixed inset-0 bg-black bg-opacity-50 flex justify-center items-center z-50">
                    <div className="bg-white rounded-xl shadow-xl w-[400px]">
                        <div className="flex justify-between items-center p-6 border-b">
                            <h2 className="text-xl font-bold">Thực hiện cấp Voucher</h2>
                            <button onClick={() => setShowModal(false)} className="text-gray-500 hover:text-gray-800"><X size={24} /></button>
                        </div>
                        <form onSubmit={handleSubmit} className="p-6 space-y-4">
                            <div>
                                <label className="block text-sm font-medium mb-1">Chọn Người dùng</label>
                                <select className="w-full border rounded-lg px-3 py-2" required
                                    value={formData.userId} onChange={(e) => setFormData({ ...formData, userId: e.target.value })}>
                                    <option value="">-- Chọn User --</option>
                                    {users.map(u => <option key={u.id} value={u.id}>{u.fullName} ({u.email})</option>)}
                                </select>
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-1">Chọn Voucher</label>
                                <select className="w-full border rounded-lg px-3 py-2" required
                                    value={formData.voucherId} onChange={(e) => setFormData({ ...formData, voucherId: e.target.value })}>
                                    <option value="">-- Chọn Voucher --</option>
                                    
                                    {/* Lọc Voucher hợp lệ ngay tại thẻ Select */}
                                    {vouchers
                                        .filter(v => v.status === 'ACTIVE' && v.quantity > 0)
                                        .map(v => <option key={v.id} value={v.id}>{v.code} (Còn: {v.quantity})</option>)
                                    }
                                </select>
                            </div>
                            <div className="mt-6 flex justify-end gap-3">
                                <button type="button" onClick={() => setShowModal(false)} className="px-4 py-2 border rounded-lg hover:bg-gray-50">Hủy</button>
                                <button type="submit" className="px-4 py-2 bg-green-600 text-white rounded-lg hover:bg-green-700">Xác nhận</button>
                            </div>
                        </form>
                    </div>
                </div>
            )}
        </div>
    );
}