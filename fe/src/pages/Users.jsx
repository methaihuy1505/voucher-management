// src/pages/Users.jsx
import { useState, useEffect } from 'react';
import { Plus, X } from 'lucide-react';
import toast from 'react-hot-toast';
import api from '../utils/api';

export default function Users() {
    const [users, setUsers] = useState([]);
    const [showModal, setShowModal] = useState(false);
    const [formData, setFormData] = useState({ fullName: '', email: '', phone: '' });

    const loadUsers = () => {
        api.get('/users')
            .then(res => {
                if (res.success) setUsers(res.data);
            })
            .catch(err => console.error(err));
    };

    useEffect(() => {
        loadUsers();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const res = await api.post('/users', formData);
            if (res.success) {
                toast.success('Thêm user thành công!');
                setShowModal(false);
                setFormData({ fullName: '', email: '', phone: '' });
                loadUsers();
            }
        } catch (err) {
            toast.error('Có lỗi xảy ra khi thêm user!');
            console.error(err);
        }
    };

    return (
        <div className="bg-white rounded-lg shadow p-6">
            <div className="flex justify-between items-center mb-6">
                <h1 className="text-2xl font-bold text-gray-800">Danh sách Người dùng</h1>
                <button onClick={() => setShowModal(true)} className="bg-blue-600 text-white px-4 py-2 rounded-lg flex items-center gap-2 hover:bg-blue-700">
                    <Plus size={20} /> Thêm User
                </button>
            </div>

            <table className="w-full text-left border-collapse">
                <thead>
                    <tr className="bg-gray-50 border-b">
                        <th className="p-4 font-semibold text-gray-600">ID</th>
                        <th className="p-4 font-semibold text-gray-600">Họ và Tên</th>
                        <th className="p-4 font-semibold text-gray-600">Email</th>
                        <th className="p-4 font-semibold text-gray-600">Số điện thoại</th>
                    </tr>
                </thead>
                <tbody>
                    {users.map((u) => (
                        <tr key={u.id} className="border-b hover:bg-gray-50">
                            <td className="p-4">{u.id}</td>
                            <td className="p-4 font-medium">{u.fullName}</td>
                            <td className="p-4">{u.email}</td>
                            <td className="p-4">{u.phone || 'N/A'}</td>
                        </tr>
                    ))}
                    {users.length === 0 && <tr><td colSpan="4" className="text-center p-4">Không có dữ liệu</td></tr>}
                </tbody>
            </table>

            {/* Modal Add User */}
            {showModal && (
                <div className="fixed inset-0 bg-black bg-opacity-50 flex justify-center items-center z-50">
                    <div className="bg-white rounded-xl shadow-xl w-[400px]">
                        <div className="flex justify-between items-center p-6 border-b">
                            <h2 className="text-xl font-bold">Thêm Người Dùng</h2>
                            <button onClick={() => setShowModal(false)} className="text-gray-500 hover:text-gray-800"><X size={24} /></button>
                        </div>
                        <form onSubmit={handleSubmit} className="p-6 space-y-4">
                            <div>
                                <label className="block text-sm font-medium mb-1">Họ và Tên</label>
                                <input type="text" className="w-full border rounded-lg px-3 py-2" required
                                    value={formData.fullName} onChange={(e) => setFormData({ ...formData, fullName: e.target.value })} />
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-1">Email</label>
                                <input type="email" className="w-full border rounded-lg px-3 py-2" required
                                    value={formData.email} onChange={(e) => setFormData({ ...formData, email: e.target.value })} />
                            </div>
                            <div>
                                <label className="block text-sm font-medium mb-1">Số điện thoại</label>
                                <input type="text" className="w-full border rounded-lg px-3 py-2"
                                    value={formData.phone} onChange={(e) => setFormData({ ...formData, phone: e.target.value })} />
                            </div>
                            <div className="mt-6 flex justify-end gap-3">
                                <button type="button" onClick={() => setShowModal(false)} className="px-4 py-2 border rounded-lg hover:bg-gray-50">Hủy</button>
                                <button type="submit" className="px-4 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700">Lưu</button>
                            </div>
                        </form>
                    </div>
                </div>
            )}
        </div>
    );
}