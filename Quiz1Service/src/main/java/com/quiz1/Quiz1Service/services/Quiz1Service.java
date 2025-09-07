package com.quiz1.Quiz1Service.services;

import java.util.List;

import com.quiz1.Quiz1Service.entities.Quiz1;

public interface Quiz1Service{
	
	Quiz1 add(Quiz1 quiz1);
	List<Quiz1> get();
	Quiz1 getOne(Long id);

}
