// src/pages/Vouchers.jsx
import { useState, useEffect } from 'react';
import { Search, Plus, Edit, Trash2, X } from 'lucide-react';
import toast from 'react-hot-toast';
import api from '../utils/api';

export default function Vouchers() {
    const [vouchers, setVouchers] = useState([]);
    const [searchCode, setSearchCode] = useState('');
    const [showModal, setShowModal] = useState(false);
    const [isEdit, setIsEdit] = useState(false);
    const [formData, setFormData] = useState({
        id: null, code: '', discountPercent: '', quantity: '', expiredDate: '', status: 'ACTIVE'
    });


    const loadVouchers = () => {
        api.get('/vouchers')
            .then(res => {
                if (res.success) setVouchers(res.data);
            })
            .catch(err => console.error(err));
    };

    useEffect(() => {
        loadVouchers();
    }, []); 
    
    const handleSearch = async () => {
        if (!searchCode.trim()) return loadVouchers();
        try {
            const res = await api.get(`/vouchers/search?code=${searchCode}`);
            if (res.success) setVouchers(res.data);
        } catch (err) {
            toast.error('Có lỗi xảy ra khi tìm kiếm!');
            console.error(err);
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            if (isEdit) {
                const updateData = { ...formData };
                delete updateData.id; 
                delete updateData.code;
                const res = await api.put(`/vouchers/${formData.id}`, updateData);
                if (res.success) toast.success('Cập nhật thành công!');
            } else {
                const res = await api.post('/vouchers', formData);
                if (res.success) toast.success('Thêm mới thành công!');
            }
            setShowModal(false);
            loadVouchers();
        } catch (err) {
            toast.error('Có lỗi xảy ra khi thêm mới!');
            console.error(err);
        }
    };

    const handleDelete = async (id) => {
        if (!window.confirm('Bạn có chắc chắn muốn xóa voucher này?')) return;
        try {
            const res = await api.delete(`/vouchers/${id}`);
            if (res.success) {
                toast.success('Xóa thành công!');
                loadVouchers();
            }
        } catch (err) {
            toast.error('Có lỗi xảy ra khi xóa!');
            console.error(err); 
        }
    };

    const openModal = (voucher = null) => {
        if (voucher) {
            setIsEdit(true);
            setFormData({ ...voucher });
        } else {
            setIsEdit(false);
            setFormData({ id: null, code: '', discountPercent: '', quantity: '', expiredDate: '', status: 'ACTIVE' });
        }
        setShowModal(true);
    };

    return (
        <div className="bg-white rounded-lg shadow p-6">
            <div className="flex justify-between items-center mb-6">
                <h1 className="text-2xl font-bold text-gray-800">Danh sách Voucher</h1>
                <div className="flex gap-4">
                    <div className="flex relative">
                        <input
                            type="text"
                            placeholder="Tìm mã voucher..."
                            className="border rounded-l-lg px-4 py-2 w-64 focus:outline-none focus:ring-2 focus:ring-blue-500"
                            value={searchCode}
                            onChange={(e) => setSearchCode(e.target.value)}
                            onKeyDown={(e) => e.key === 'Enter' && handleSearch()}
                        />
                        <button onClick={handleSearch} className="bg-gray-100 border border-l-0 rounded-r-lg px-3 hover:bg-gray-200">
                            <Search size={20} className="text-gray-600" />
                        </button>
                    </div>
                    <button onClick={() => openModal()} className="bg-blue-600 text-white px-4 py-2 rounded-lg flex items-center gap-2 hover:bg-blue-700">
                        <Plus size={20} /> Thêm mới
                    </button>
                </div>
            </div>

            <table className="w-full text-left border-collapse">
                <thead>
                    <tr className="bg-gray-50 border-b">
                        <th className="p-4 font-semibold text-gray-600">ID</th>
                        <th className="p-4 font-semibold text-gray-600">Code</th>
                        <th className="p-4 font-semibold text-gray-600">Giảm giá</th>
                        <th className="p-4 font-semibold text-gray-600">Số lượng</th>
                        <th className="p-4 font-semibold text-gray-600">Hết hạn</th>
                        <th className="p-4 font-semibold text-gray-600">Trạng thái</th>
                        <th className="p-4 font-semibold text-gray-600">Hành động</th>
                    </tr>
                </thead>
                <tbody>
                    {vouchers.map((v) => (
                        <tr key={v.id} className="border-b hover:bg-gray-50">
                            <td className="p-4">{v.id}</td>
                            <td className="p-4 font-bold text-blue-600">{v.code}</td>
                            <td className="p-4">{v.discountPercent}%</td>
                            <td className="p-4">{v.quantity}</td>
                            <td className="p-4">{v.expiredDate}</td>
                            <td className="p-4">
                                <span className={`px-2 py-1 rounded-full text-xs font-semibold ${v.status === 'ACTIVE' ? 'bg-green-100 text-green-700' : 'bg-red-100 text-red-700'}`}>
                                    {v.status}
                                </span>
                            </td>
                            <td className="p-4 flex gap-2">
                                <button onClick={() => openModal(v)} className="p-2 text-yellow-600 hover:bg-yellow-50 rounded"><Edit size={18} /></button>
                                <button onClick={() => handleDelete(v.id)} className="p-2 text-red-600 hover:bg-red-50 rounded"><Trash2 size={18} /></button>
                            </td>
                        </tr>
                    ))}
                    {vouchers.length === 0 && (
                        <tr><td colSpan="7" className="text-center p-4 text-gray-500">Không có dữ liệu</td></tr>
                    )}
                </tbody>
            </table>

            {/* Modal Form */}
            {showModal && (
                <div className="fixed inset-0 bg-black bg-opacity-50 flex justify-center items-center z-50">
                    <div className="bg-white rounded-xl shadow-xl w-[500px]">
                        <div className="flex justify-between items-center p-6 border-b">
                            <h2 className="text-xl font-bold">{isEdit ? 'Cập nhật Voucher' : 'Thêm Voucher Mới'}</h2>
                            <button onClick={() => setShowModal(false)} className="text-gray-500 hover:text-gray-800"><X size={24} /></button>
                        </div>
                        <form onSubmit={handleSubmit} className="p-6 space-y-4">
                            <div>
                                <label className="block text-sm font-medium mb-1">Mã Voucher</label>
                                <input type="text" disabled={isEdit} className="w-full border rounded-lg px-3 py-2 disabled:bg-gray-100" required
                                    value={formData.code} onChange={(e) => setFormData({ ...formData, code: e.target.value.toUpperCase() })} />
                            </div>
                            <div className="flex gap-4">
                                <div className="flex-1">
                                    <label className="block text-sm font-medium mb-1">Giảm giá (%)</label>
                                    <input type="number" min="1" max="100" className="w-full border rounded-lg px-3 py-2" required
                                        value={formData.discountPercent} onChange={(e) => setFormData({ ...formData, discountPercent: Number(e.target.value) })} />
                                </div>
                                <div className="flex-1">
                                    <label className="block text-sm font-medium mb-1">Số lượng</label>
                                    <input type="number" min="0" className="w-full border rounded-lg px-3 py-2" required
                                        value={formData.quantity} onChange={(e) => setFormData({ ...formData, quantity: Number(e.target.value) })} />
                                </div>
                            </div>
                            <div className="flex gap-4">
                                <div className="flex-1">
                                    <label className="block text-sm font-medium mb-1">Ngày hết hạn</label>
                                    <input type="date" className="w-full border rounded-lg px-3 py-2" required
                                        value={formData.expiredDate} onChange={(e) => setFormData({ ...formData, expiredDate: e.target.value })} />
                                </div>
                                <div className="flex-1">
                                    <label className="block text-sm font-medium mb-1">Trạng thái</label>
                                    <select className="w-full border rounded-lg px-3 py-2" value={formData.status} onChange={(e) => setFormData({ ...formData, status: e.target.value })}>
                                        <option value="ACTIVE">ACTIVE</option>
                                        <option value="INACTIVE">INACTIVE</option>
                                    </select>
                                </div>
                            </div>
                            <div className="mt-6 flex justify-end gap-3">
                                <button type="button" onClick={() => setShowModal(false)} className="px-4 py-2 border rounded-lg hover:bg-gray-50">Hủy</button>
                                <button type="submit" className="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700">Lưu thông tin</button>
                            </div>
                        </form>
                    </div>
                </div>
            )}
        </div>
    );
}