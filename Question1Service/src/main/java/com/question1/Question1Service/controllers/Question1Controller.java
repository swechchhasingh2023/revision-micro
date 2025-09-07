package com.question1.Question1Service.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.question1.Question1Service.entities.Question1;
import com.question1.Question1Service.services.Question1Services;

@RestController
@RequestMapping("question1")
public class Question1Controller {
	
	@Autowired
	private Question1Services question1Services;
	
	//add user
	@PostMapping
	public Question1 create(@RequestBody Question1 question) {
		return question1Services.create(question);
	}
	
	@GetMapping
	public List<Question1> get(){
		return question1Services.get();
	}
	
	@GetMapping("/{questionId}")
	public Question1 getOne(@PathVariable("questionId") Long questionId) {
		return question1Services.getOne(questionId);
	}
	
	// get all question on specific quiz
	@GetMapping("/quiz1/{quizId}")
	public List<Question1> getQuestionsOfQuiz(@PathVariable("quizId") Long quizId){
		return question1Services.getQuestionsOfQuiz(quizId);
	}
	
	
}
