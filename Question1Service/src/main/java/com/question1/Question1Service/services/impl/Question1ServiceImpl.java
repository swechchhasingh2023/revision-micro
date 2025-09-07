package com.question1.Question1Service.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.question1.Question1Service.entities.Question1;
import com.question1.Question1Service.repositories.Question1Repository;
import com.question1.Question1Service.services.Question1Services;

@Service
public class Question1ServiceImpl implements Question1Services {
	
	@Autowired
	private Question1Repository question1Repository;

	
	@PostMapping
	public Question1 create(Question1 question) {
		return question1Repository.save(question);
	}

	@Override
	public List<Question1> get() {
		return question1Repository.findAll();
	}

	@Override
	public Question1 getOne(Long id) {
		return question1Repository.findById(id).orElseThrow(()->new RuntimeException("Que not found"));
	}

	@Override
	public List<Question1> getQuestionsOfQuiz(Long quizId) {
		return question1Repository.findByQuizId(quizId);
	}

}
