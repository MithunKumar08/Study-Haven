import React, { useState, useEffect } from 'react';
import ApiService from '../service/ApiService';
import { useNavigate } from 'react-router-dom';
import './FirstPage.css';

const CourseListPage = () => {
    const [courses, setCourses] = useState([]);
    const [error, setError] = useState('');
    const navigate = useNavigate();

    useEffect(() => {
        const fetchCourses = async () => {
            try {
                const response = await ApiService.getAllCourses();
                setCourses(response);
            } catch (error) {
                if (!error.response) {
                    setError('Network error: Please check your connection or server.');
                } else {
                    setError(`Error: ${error.response.status} - ${error.response.statusText}`);
                }
                console.error('Error fetching courses:', error);
            }
        };

        fetchCourses();
    }, []);

    const handleQuiz = (courseId) => {
        navigate(`/quiz/${courseId}`);
    };

    const handleImageClick = (courseId) => {
        navigate(`/course/${courseId}`);
    };

    return (
        <section className="course-results">
            <h2>All Courses</h2>
            {error && <p className="error-message">{error}</p>}
            {courses.length > 0 ? (
                <div className="course-list">
                    {courses.map((course) => (
                        <div key={course.courseId} className="course-list-item">
                            <img
                                className="course-list-item-image"
                                src={`http://localhost:3000/assets/images/${course.courseTitle}.png`}
                                alt={course.courseTitle}
                                onClick={() => handleImageClick(course.courseId)}
                            />
                            <div className="course-details">
                                <h3>{course.courseTitle}</h3>
                                <p>Description: {course.courseDescription}</p>
                            </div>
                            <button className="quiz-button" onClick={() => handleQuiz(course.courseId)}>Quiz</button>
                        </div>
                    ))}
                </div>
            ) : (
                <p>No courses available.</p>
            )}
        </section>
    );
};

export default CourseListPage;