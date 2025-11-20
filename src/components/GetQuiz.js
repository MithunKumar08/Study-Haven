import React, { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import ApiService from '../service/ApiService';
import './GetQuiz.css';

const QuizPage = () => {
  const { quizId } = useParams();
  const [questions, setQuestions] = useState([]);
  const [responses, setResponses] = useState({});
  const [result, setResult] = useState(null);

  useEffect(() => {
    const fetchQuestions = async () => {
      try {
        const quizQuestions = await ApiService.getQuizQuestions(quizId);
        console.log('Fetched quiz questions:', quizQuestions);
        setQuestions(quizQuestions);
      } catch (error) {
        console.error('Error fetching quiz questions:', error.message);
      }
    };
    fetchQuestions();
  }, [quizId]);

  const handleChange = (questionId, response) => {
    setResponses(prevResponses => ({
      ...prevResponses,
      [questionId]: response
    }));
  };

  const handleSubmit = async () => {
    const formattedResponses = Object.keys(responses).map(questionId => ({
      id: parseInt(questionId),
      response: responses[questionId]
    }));

    try {
      const result = await ApiService.submitQuiz(quizId, formattedResponses);
      console.log('Quiz submitted, result:', result);
      setResult(result);
    } catch (error) {
      console.error('Error submitting quiz:', error.message);
    }
  };

  return (
    <div className="getquiz-container">
      {result !== null && <p className="result">Your score: {result}</p>}
      {questions.length > 0 ? (
        <div>
          <h3>Quiz Questions:</h3>
          <ul>
            {questions.map((question, index) => (
              <li key={index} className="question-card">
                <p>{question.questionTitle}</p>
                <ul>
                  {[question.option1, question.option2, question.option3, question.option4].map((option, idx) => (
                    <li key={idx}>
                      <label>
                        <input
                          type="radio"
                          name={`question-${question.id}`}
                          value={option}
                          onChange={() => handleChange(question.id, option)}
                        />
                        {option}
                      </label>
                    </li>
                  ))}
                </ul>
              </li>
            ))}
          </ul>
          <button onClick={handleSubmit}>Submit Quiz</button>
        </div>
      ) : (
        <p>Loading quiz questions...</p>
      )}
    </div>
  );
};

export default QuizPage;