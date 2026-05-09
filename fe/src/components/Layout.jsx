// src/components/Layout.jsx
import { Outlet, NavLink } from 'react-router-dom';
import { Ticket, Users, History } from 'lucide-react';
import { Toaster } from 'react-hot-toast';

export default function Layout() {
    const navItems = [
        { path: '/vouchers', icon: Ticket, label: 'Quản lý Voucher' },
        { path: '/users', icon: Users, label: 'Quản lý User' },
        { path: '/usages', icon: History, label: 'Lịch sử sử dụng' },
    ];

    return (
        <div className="flex min-h-screen bg-gray-100">
            {/* Sidebar */}
            <aside className="w-64 bg-gray-800 text-white flex flex-col">
                <div className="p-4 text-xl font-bold border-b border-gray-700 text-center">
                    VOUCHER MANAGEMENT
                </div>
                <nav className="flex-1 p-4 space-y-2">
                    {navItems.map((item) => (
                        <NavLink
                            key={item.path}
                            to={item.path}
                            className={({ isActive }) =>
                                `flex items-center gap-3 p-3 rounded-lg transition-colors ${
                                    isActive ? 'bg-blue-600' : 'hover:bg-gray-700'
                                }`
                            }
                        >
                            <item.icon size={20} />
                            <span>{item.label}</span>
                        </NavLink>
                    ))}
                </nav>
            </aside>

            {/* Main Content */}
            <main className="flex-1 p-8 overflow-y-auto">
                <Outlet />
            </main>
            
            <Toaster position="top-right" />
        </div>
    );
}