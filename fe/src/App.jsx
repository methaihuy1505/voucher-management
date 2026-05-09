// src/App.jsx
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import Layout from './components/Layout';
import Vouchers from './pages/Vouchers';
import Users from './pages/Users';
import Usages from './pages/Usages';

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<Layout />}>
                    <Route index element={<Navigate to="/vouchers" replace />} />
                    <Route path="vouchers" element={<Vouchers />} />
                    <Route path="users" element={<Users />} />
                    <Route path="usages" element={<Usages />} />
                </Route>
            </Routes>
        </BrowserRouter>
    );
}

export default App;