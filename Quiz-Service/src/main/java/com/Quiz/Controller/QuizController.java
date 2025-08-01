package com.Quiz.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Quiz.DAO.QuizDto;
import com.Quiz.Service.QuizService;
import com.Quiz.model.Question_Wrapper;
import com.Quiz.model.Response;

@RestController
@RequestMapping("/quiz")
public class QuizController {
	@Autowired
	QuizService quizService;

	@PostMapping("/create")

	public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto
			) {
//		return quizService.createQuiz(language, numQ, tittle);
		return quizService.createQuiz(quizDto.getLanguage(),quizDto.getNumQ(),quizDto.getTittle());
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<List<Question_Wrapper>> getQuizQuestions(@PathVariable Integer id) {
		return quizService.getQuizQuestions(id);

	}

	@PostMapping("/submit/{id}")
	public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> response) {
	
	return 	quizService.calculateresult(id,response);

	}
//	@PostMapping("/submit/{id}")
//	public ResponseEntity<Integer> submitQuiz(
//	        @PathVariable Integer id,
//	        @RequestBody List<Response> responseList) {
//
//	    return quizService.calculateresult(id, responseList);
//	}

}
