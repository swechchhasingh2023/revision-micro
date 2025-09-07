package com.question1.Question1Service.services;

import java.util.List;

import com.question1.Question1Service.entities.Question1;

public interface Question1Services {
	
	Question1 create(Question1 question);
	List<Question1> get();
	Question1 getOne(Long id);
	
	List<Question1> getQuestionsOfQuiz(Long quizId);

}
