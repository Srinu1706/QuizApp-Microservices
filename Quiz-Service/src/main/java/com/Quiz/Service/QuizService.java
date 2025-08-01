package com.Quiz.Service;

import java.util.ArrayList;


import java.util.List;
import java.util.Optional;

import org.bouncycastle.util.Integers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
//import com.Quiz.DAO.QuestionDAO;
import com.Quiz.DAO.QuizDao;
import com.Quiz.feign.QuizInterface;
import com.Quiz.model.Question_Wrapper;
//import com.Quiz.model.Questions;
import com.Quiz.model.Quiz;
import com.Quiz.model.Response;

@Service
public class QuizService {

	@Autowired
	QuizDao quizDao;
//	@Autowired
//	QuestionDAO questionDAO;
	
	@Autowired
	QuizInterface quizInterface;

	public ResponseEntity<String> createQuiz(String language, int numQ, String title) {
		List<Integer> questions=quizInterface.getQuestionsForQuiz(language, numQ).getBody();
		Quiz quiz= new Quiz();
		quiz.setTiitle(title);
//		quiz.setQuestionIds(questions);
		quiz.setQuestionids(questions);
		quizDao.save(quiz);
//		quiz.setId(Integer);
		return ResponseEntity.ok("Quiz created successfully");

	}

	public ResponseEntity<List<Question_Wrapper>> getQuizQuestions(Integer id) {
		Quiz quiz = quizDao.findById(id).get();
		List<Integer> questionids=quiz.getQuestionids();
		
		ResponseEntity<List<Question_Wrapper>> questions= quizInterface.getQuestionsFromId(questionids);
	
//		return new ResponseEntity<List<Question_Wrapper>>(questions, HttpStatus.OK);
		return questions;
	}

	public ResponseEntity<Integer> calculateresult(Integer id, List<Response> responses) {
		ResponseEntity<Integer> score=quizInterface.getScore(responses);
	return score;
	}
}
//	public ResponseEntity<Integer> calculateresult(Integer id, List<Response> responses) {
////	    Quiz quiz = quizDao.findById(id).orElse(null);
////	    if (quiz == null) {
////	        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
////	    }
////
////	    List<Questions> questions = quiz.getQuestions();
//		int right = 0;
////
////	    for (Response response : responses) {
////	        for (Questions question : questions) {
////	            if (question.getId() == response.getId()) {
////	                if (question.getRightAnswer().equalsIgnoreCase(response.getResponse())) {
////	                    right++;
////	                }
////	                break; 
////	            }
////	        }
////	    }
//
//	    return new ResponseEntity<>(right, HttpStatus.OK);
//	}
//
//}
