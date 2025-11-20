import React, { useState } from 'react';
import ApiService from '../service/ApiService';
import { useNavigate } from 'react-router-dom';

function RegisterPage() {
    const navigate = useNavigate();

    const [formData, setFormData] = useState({
        userName: '',
        userEmail: '',
        userPassword: '',
        role: 'ROLE_USER' // Set default role to 'ROLE_USER'
    });

    const [errorMessage, setErrorMessage] = useState('');
    const [successMessage, setSuccessMessage] = useState('');

    const handleInputChange = (e) => {
        const { name, value } = e.target;
        setFormData({ ...formData, [name]: value });
    };

    const validateForm = () => {
        const { userName, userEmail, userPassword } = formData;
        if (!userName || !userEmail || !userPassword) {
            return false;
        }
        return true;
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        if (!validateForm()) {
            setErrorMessage('Please fill all the fields.');
            setTimeout(() => setErrorMessage(''), 5000);
            return;
        }
        try {
            // Setting USER as default
            const registrationData = { ...formData, role: 'ROLE_USER' };

            // Call the register method from ApiService
            const response = await ApiService.registerUser(registrationData);

            
            if (response.status === 201) {
                // Clear the form fields after successful registration
                setFormData({
                    userName: '',
                    userEmail: '',
                    userPassword: '',
                    role: 'ROLE_USER'
                });
                setSuccessMessage('User registered successfully');
                setTimeout(() => {
                    setSuccessMessage('');
                    navigate('/login'); // Navigate after showing the success message
                }, 3000);
            } else if (response.status === 409) {
                setErrorMessage('User already registered');
                setTimeout(() => setErrorMessage(''), 5000);
            } else {
                setErrorMessage('An unexpected error occurred');
                setTimeout(() => setErrorMessage(''), 5000);
            }
        } catch (error) {
            setErrorMessage(error.response?.data?.message || error.message);
            setTimeout(() => setErrorMessage(''), 5000);
        }
    };

    return (
        <div className="auth-container">
            {errorMessage && <p className="error-message">{errorMessage}</p>}
            {successMessage && <p className="success-message">{successMessage}</p>}
            <h2>Sign Up</h2>
            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Name:</label>
                    <input type="text" name="userName" value={formData.userName} onChange={handleInputChange} required />
                </div>
                <div className="form-group">
                    <label>Email:</label>
                    <input type="email" name="userEmail" value={formData.userEmail} onChange={handleInputChange} required />
                </div>
                <div className="form-group">
                    <label>Password:</label>
                    <input type="password" name="userPassword" value={formData.userPassword} onChange={handleInputChange} required />
                </div>
                <button type="submit">Register</button>
            </form>
            <p className="register-link">
                Already have an account? <a href="/login">Login</a>
            </p>
        </div>
    );
}

export default RegisterPage;