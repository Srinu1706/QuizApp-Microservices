package com.Quiz.Controller;

import java.util.List;

import org.hibernate.cfg.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Quiz.Service.QuestionService;
import com.Quiz.model.Question_Wrapper;
import com.Quiz.model.Questions;
import com.Quiz.model.Response;

@RestController
@RequestMapping("Question")
public class QuestionController {
	@Autowired
	QuestionService QuestionService;



	@GetMapping("/Questions")
	public ResponseEntity<List<Questions>> Questions() {
		return QuestionService.getallQuestions();
	}

	@GetMapping("/Language/{Language}")
	public ResponseEntity<List<Questions>> GetQuestionByLanguage(@PathVariable String Language) {
		return QuestionService.GetQuestionByLanguage(Language);
	}

	@PostMapping("/Add")
	public ResponseEntity<String> Addquestion(@RequestBody Questions Questions) {
		return QuestionService.addquestion(Questions);
	}

	@DeleteMapping("/Delete/{id}")
	public ResponseEntity<String> deleteQuestion(@PathVariable int id) {
		return QuestionService.deletequestionbyid(id);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateQuestion(@PathVariable int id, @RequestBody Questions updatedQuestion) {
		updatedQuestion.setId(id);
		return QuestionService.updateQuestion(updatedQuestion);
	}

	@GetMapping("/generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String language, @RequestParam Integer numQ) {
	    return QuestionService.GetQuestionForQuiz(language, numQ);
	}

	@PostMapping("/getquestions")
	public ResponseEntity<List<Question_Wrapper>> getQuestionsFromId
	(@RequestBody List<Integer> questionIds){

		return QuestionService.getQuestionsFromId(questionIds);
	}
	@PostMapping("/getscore")
	public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
		return QuestionService.getScore(responses);
	}
	
}
