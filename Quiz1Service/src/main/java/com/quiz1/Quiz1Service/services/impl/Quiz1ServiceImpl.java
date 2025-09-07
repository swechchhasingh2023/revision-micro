package com.quiz1.Quiz1Service.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.quiz1.Quiz1Service.entities.Quiz1;
import com.quiz1.Quiz1Service.repositories.Quiz1Repository;
import com.quiz1.Quiz1Service.services.Question1Client;
import com.quiz1.Quiz1Service.services.Quiz1Service;

@Service
public class Quiz1ServiceImpl implements Quiz1Service{
	
	private Quiz1Repository quiz1Repository;
	private Question1Client question1Client;
	

	public Quiz1ServiceImpl(Quiz1Repository quiz1Repository, Question1Client question1Client) {
		super();
		this.quiz1Repository = quiz1Repository;
		this.question1Client = question1Client;
	}

	@Override
	public Quiz1 add(Quiz1 quiz1) {
		return quiz1Repository.save(quiz1);
	}

//	@Override
//	public List<Quiz1> get() {
//		return quiz1Repository.findAll();
//	}
	
	@Override
	public List<Quiz1> get() {
		List<Quiz1> quizez = quiz1Repository.findAll();
		List<Quiz1> newQuizList = quizez.stream().map((quiz)->{
			quiz.setQuestions(question1Client.getQuestionOfQuiz(quiz.getId()));
			return quiz;
		}).collect(Collectors.toList());
		return newQuizList;
	}

	@Override
	public Quiz1 getOne(Long id) {
		Quiz1 quiz = quiz1Repository.findById(id).orElseThrow(()-> new RuntimeException("No found with this id"));
		quiz.setQuestions(question1Client.getQuestionOfQuiz(quiz.getId()));
		return quiz;
	}

}
