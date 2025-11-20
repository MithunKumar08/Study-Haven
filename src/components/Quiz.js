import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import ApiService from '../service/ApiService';
import './Quiz.css'

const Quiz = () => {
  const { courseId } = useParams();
  const [course, setCourse] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    const fetchCourse = async () => {
      try {
        const response = await ApiService.getCourseById(courseId);
        console.log('Fetched course:', response);
        setCourse(response);
      } catch (error) {
        console.error('Error fetching course:', error.message);
      }
    };
    fetchCourse();
  }, [courseId]);

  const handleQuiz = async () => {
    try {
      const createdQuizId = await ApiService.createQuiz(course.courseTitle, courseId);
      console.log('Quiz created with ID:', createdQuizId);
      navigate(`/getquiz/${createdQuizId}`);
    } catch (error) {
      console.error('Error creating quiz:', error.message);
    }
  };

  return (
    <div className='quiz-container'>
      {course ? (
        <div>
          <h2>QUIZ on {course.courseTitle}</h2>
          <p>{course.courseDescription}</p>
          <div>
            <h3>Instructions to take Quiz:</h3>
            <ul>
              <li>Ensure you have a stable internet connection before starting the quiz.</li>
              <li>Read each question carefully before selecting your answer.</li>
              <li>There is no negative marking, so attempt all questions.</li>
              <li>Do not refresh the page or navigate away during the quiz.</li>
              <li>Once you submit your answers, you cannot change them.</li>
            </ul>
          </div>
          <div>
            <h3>Click the Below Button to Take QUIZ:</h3>
            <button onClick={handleQuiz}>ATTEMPT QUIZ</button>
          </div>
        </div>
      ) : (
        <p>Loading course details...</p>
      )}
    </div>
  );
};

export default Quiz;