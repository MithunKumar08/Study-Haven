import React from 'react';
import { NavLink, useNavigate } from 'react-router-dom';
import ApiService from '../service/ApiService';
import './Navbar.css';

function Navbar() {
    const isAuthenticated = ApiService.isAuthenticated();
    const isAdmin = ApiService.isAdmin();
    const isUser = ApiService.isUser();
    const navigate = useNavigate();

    console.log('isUser:', isUser);
    console.log('isAdmin:', isAdmin);
    console.log('isAuthenticated:', isAuthenticated);

    const handleLogout = () => {
        const isLogout = window.confirm('Are you sure you want to logout this user?');
        if (isLogout) {
            ApiService.logout();
            navigate('/home');
        }
    };

    return (
        <nav className="navbar">
            <div className="navbar-brand">
                <NavLink to="/home">Study Heaven</NavLink>
            </div>
            <ul className="navbar-ul">
                <li><NavLink to="/home" activeclassname="active">Home</NavLink></li>
                {isAdmin && <li><NavLink to="/admin" activeclassname="active">Admin</NavLink></li>}
                {isAuthenticated && <li><NavLink to="/course" activeclassname="active">Courses</NavLink></li>}
                {!isAuthenticated && <li><NavLink to="/login" activeclassname="active">Login</NavLink></li>}
                {!isAuthenticated && <li><NavLink to="/register" activeclassname="active">Register</NavLink></li>}
                {isAuthenticated && <li><button className="logout-button" onClick={handleLogout}>Logout</button></li>}
            </ul>
        </nav>
    );
}

export default Navbar;