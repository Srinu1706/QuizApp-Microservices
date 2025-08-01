package com.Quiz.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.Quiz.model.Question_Wrapper;
import com.Quiz.model.Response;

@FeignClient("QUESTIONS1-SERVICE")
public interface QuizInterface {
	@GetMapping("Question/generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String language, @RequestParam Integer numQ);

	@PostMapping("Question/getquestions")
	public ResponseEntity<List<Question_Wrapper>> getQuestionsFromId
	(@RequestBody List<Integer> questionIds);
	@PostMapping("Question/getscore")
	public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);
	
}
