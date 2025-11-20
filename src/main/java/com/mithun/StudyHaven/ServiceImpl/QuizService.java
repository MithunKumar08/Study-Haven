package com.mithun.StudyHaven.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mithun.StudyHaven.dao.QuestionDao;
import com.mithun.StudyHaven.dao.QuizDao;
import com.mithun.StudyHaven.dto.QuestionWrapper;
import com.mithun.StudyHaven.dto.Response;
import com.mithun.StudyHaven.model.Question;
import com.mithun.StudyHaven.model.Quiz;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;


    public ResponseEntity<Integer> createQuiz(String category, String title) {

        List<Question> questions = questionDao.findRandomQuestionsByCategory(category);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        Quiz saveQuiz = quizDao.save(quiz);

        return new ResponseEntity<>(saveQuiz.getId(), HttpStatus.CREATED);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questionsFromDB = quiz.get().getQuestions();
        List<QuestionWrapper> questionsForUser = new ArrayList<>();
        for(Question q : questionsFromDB){
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionsForUser.add(qw);
        }

        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);

    }

    
    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        Quiz quiz = quizDao.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
        List<Question> questions = quiz.getQuestions();
        int right = 0;

        for (Response response : responses) {
            for (Question question : questions) {
                if (question.getId().equals(response.getId()) && response.getResponse().equals(question.getRightAnswer())) {
                    right++;
                    break; // Exit the inner loop once a match is found
                }
            }
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
