package com.raghu.quiz_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import com.raghu.quiz_service.dao.QuizDao;
import com.raghu.quiz_service.feign.QuizInterface;
import com.raghu.quiz_service.model.QuestionWrapper;
import com.raghu.quiz_service.model.Quiz;
import com.raghu.quiz_service.model.Response;


@Service
public class QuizService {
	
	
	@Autowired
	QuizDao quizDao;
	
	
	  @Autowired
	  QuizInterface quizInterface;
	
	/*@Autowired
	QuestionDao questionDao;*/

	public ResponseEntity<String> createQuiz(String category, int num, String title) {
		
		
		List<Integer> questions = quizInterface.getQuestionsForQuiz(category, num).getBody();
		
		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestionIds(questions);
		quizDao.save(quiz);
		
		return new ResponseEntity<String>("success", HttpStatus.CREATED);	
		
	}

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
		
		Quiz quiz = quizDao.findById(id).get();
		List<Integer> questionsIds = quiz.getQuestionIds();
		ResponseEntity<List<QuestionWrapper>>questions = quizInterface.getQuestionsFromId(questionsIds);
		return questions;

	
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
		
		ResponseEntity<Integer> score = quizInterface.getScore(responses);
		
		return score;
	

	}

}
