package com.quiz1.Quiz1Service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz1.Quiz1Service.entities.Quiz1;
import com.quiz1.Quiz1Service.services.Quiz1Service;

@RestController
@RequestMapping("quiz1")
public class Quiz1Controller {
	
	private Quiz1Service quiz1Service;
	
	
	
	public Quiz1Controller(Quiz1Service quiz1Service) {
		super();
		this.quiz1Service = quiz1Service;
	}

	@PostMapping
	public Quiz1 add(@RequestBody Quiz1 quiz1) {
		return quiz1Service.add(quiz1);
	}
	
	@GetMapping
	public List<Quiz1> get(){
		return quiz1Service.get();
	}
	
	@GetMapping("/{id}")
	public Quiz1 getOne(@PathVariable("id") Long id) {
		return quiz1Service.getOne(id);
	}
}
