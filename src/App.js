import React from 'react';
import { BrowserRouter , Routes, Route } from 'react-router-dom';
import Navbar from './common/Navbar';
import LoginPage from './authentication/LoginPage';
import RegisterPage from './authentication/RegistrationPage';
import HomePage from './home/HomePage';
import Footer from './common/Footer';
import FirstPage from './components/FirstPage';
import Resource from './components/Resource';
import Quiz from './components/Quiz';
import QuizPage from './components/GetQuiz';
import AddSources from './components/AddSources'

function App() {
  return (
    <BrowserRouter>
      <div className="App">
        <Navbar />
        <div className="content">
          <Routes>
            {/* Public Routes */}
            <Route exact path="/login" element={<LoginPage />} />
            <Route path="/register" element={<RegisterPage />} />
            <Route path="/home" element={<HomePage />} />
            <Route path="/" element={<HomePage />} />
            <Route path="/course" element={<FirstPage />} />
            <Route path="/course/:courseId" element={<Resource />} />
            <Route path="/quiz/:courseId" element={<Quiz />} />
            <Route path="/getquiz/:quizId" element={<QuizPage />} />
            <Route path="/admin" element={<AddSources />} />
          </Routes>
        </div>
        <Footer />
      </div>
    </BrowserRouter>
  );
}

export default App;