
// export default LoginPage;
import React, { useState } from "react";
import { useNavigate, useLocation } from "react-router-dom";
import ApiService from "../service/ApiService";
import './LoginPage.css'

function LoginPage() {
    const [userName, setUserName] = useState('');
    const [userPassword, setUserPassword] = useState('');
    const [error, setError] = useState('');
    const navigate = useNavigate();
    const location = useLocation();

    const from = location.state?.from?.pathname || '/course';

    const handleSubmit = async (e) => {
        e.preventDefault();

        if (!userName || !userPassword) {
            setError('Please fill in all fields.');
            setTimeout(() => setError(''), 5000);
            return;
        }

        try {
            const response = await ApiService.loginUser({ userName, userPassword });
            if (response) {
                localStorage.setItem('token', response.token);
                localStorage.setItem('role', response.role);
                console.log('Stored role:', response.role); 
                navigate(from, { replace: true });
            }
        } catch (error) {
            if (error.response?.status === 401) {
                setError('Username or password not valid.');
            } else {
                setError(error.response?.data?.message || error.message);
            }
            setTimeout(() => setError(''), 5000);
        }
    };

    return (
        <div className="auth-container">
            <h2>Login</h2>
            {error && <p className="error-message">{error}</p>}
            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Username: </label>
                    <input
                        type="text"
                        value={userName}
                        onChange={(e) => setUserName(e.target.value)}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Password: </label>
                    <input
                        type="password"
                        value={userPassword}
                        onChange={(e) => setUserPassword(e.target.value)}
                        required
                    />
                </div>
                <button type="submit">Login</button>
            </form>

            <p className="register-link">
                Don't have an account? <a href="/register">Register</a>
            </p>
        </div>
    );
}

export default LoginPage;