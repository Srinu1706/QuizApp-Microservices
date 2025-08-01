package com.Quiz.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Quiz.DAO.QuestionDAO;
import com.Quiz.model.Question_Wrapper;
import com.Quiz.model.Questions;
import com.Quiz.model.Response;

@Service
public class QuestionService {
	@Autowired
	QuestionDAO QuestionDAO;

	public ResponseEntity<List<Questions>> getallQuestions() {
		try {
			return new ResponseEntity<List<Questions>>(QuestionDAO.findAll(), HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<List<Questions>>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
	}

	public ResponseEntity<List<Questions>> GetQuestionByLanguage(String language) {
		try {

			return new ResponseEntity<List<Questions>>(QuestionDAO.findByLanguage(language), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<List<Questions>>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
		}
	}

	public ResponseEntity<String> addquestion(Questions Question) {
		try {
			QuestionDAO.save(Question);
			return new ResponseEntity<>("Sucess", HttpStatus.CREATED);
		} catch (Exception E) {
			E.printStackTrace();
			return new ResponseEntity<String>("Failed to add question", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

//	public ResponseEntity<String> deletequestionbyid(int id) {
//		try {
//			QuestionDAO.deleteById(id);
//			return new ResponseEntity<>("Question with id " + id + " deleted successfully.", HttpStatus.NO_CONTENT);
//		} catch (Exception E) {
//			E.printStackTrace();
//			return new ResponseEntity<String>("Error Occuring While Deleting Question",
//					HttpStatus.INTERNAL_SERVER_ERROR);
//		}

//	}
	public ResponseEntity<String> deletequestionbyid(int id) {
	    try {
	        if (!QuestionDAO.existsById(id)) {
	            return new ResponseEntity<>("Question with id " + id + " not found.", HttpStatus.NOT_FOUND);
	        }

	        QuestionDAO.deleteById(id);
	        return new ResponseEntity<>("Question with id " + id + " deleted successfully.", HttpStatus.OK);

	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ResponseEntity<>("Error Occurring While Deleting Question",
	                HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}


	public ResponseEntity<String> updateQuestion(Questions updatedQuestion) {
		try {
			QuestionDAO.save(updatedQuestion);
			return new ResponseEntity<>("Question with id " + updatedQuestion.getId() + " updated successfully.",
					HttpStatus.OK);
		} catch (Exception E) {
			E.printStackTrace();
			return new ResponseEntity<String>(
					"Failed to update question with id  " + updatedQuestion.getId() + " updated successfully.",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	public ResponseEntity<List<Integer>> GetQuestionForQuiz(String language, Integer numQ) {
		List<Integer> questions = QuestionDAO.FindQuestionsByLanguage(language, numQ);
		return new ResponseEntity<>(questions, HttpStatus.OK);
	}

	public ResponseEntity<List<Question_Wrapper>> getQuestionsFromId(List<Integer> questionIds) {
		List<Question_Wrapper> wrappers = new ArrayList<>();
		List<Questions> questions = new ArrayList<>();
		for (Integer id : questionIds) {
			questions.add(QuestionDAO.findById(id).get());
		}
		for (Questions question : questions) {
			Question_Wrapper wrapper = new Question_Wrapper();
			wrapper.setId(question.getId());
			 wrapper.setQuestion_title(question.getQuestion_title());
			wrapper.setOption1(question.getOption1());
			wrapper.setOption2(question.getOption2());
			wrapper.setOption3(question.getOption3());
			wrapper.setOption4(question.getOption4());
			wrappers.add(wrapper);

		}
		return new ResponseEntity<>(wrappers, HttpStatus.OK);
	}

//	public ResponseEntity<Integer> getScore(List<Response> responses) {
//		int right = 0;
//
//		for (Response response : responses) {
//			Questions question = QuestionDAO.findById(response.getId()).orElse(null);
//			if (question != null && response.getResponse().equalsIgnoreCase(question.getRightAnswer())) {
//				right++;
//			}
//		}
//
//		return new ResponseEntity<>(right, HttpStatus.OK);
//	}
	public ResponseEntity<Integer> getScore(List<Response> responses) {
	    int right = 0;

	    for (Response response : responses) {
	        Questions question = QuestionDAO.findById(response.getId()).orElse(null);
	        if (question != null && 
	            response.getResponse() != null && 
	            response.getResponse().equalsIgnoreCase(question.getRightAnswer())) {
	            right++;
	        }
	    }

	    return new ResponseEntity<>(right, HttpStatus.OK);
	}


	}
