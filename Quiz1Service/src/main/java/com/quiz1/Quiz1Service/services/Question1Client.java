package com.quiz1.Quiz1Service.services;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.quiz1.Quiz1Service.entities.Question1;

//@FeignClient(url= "http://localhost:9091", value="Question-Client")
@FeignClient(name="QUESTION1-SERVICE")
public interface Question1Client {
	
	@GetMapping("/question1/quiz1/{quizId}")
	List<Question1> getQuestionOfQuiz(@PathVariable("quizId") Long quizId);

}
