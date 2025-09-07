package com.quiz1.Quiz1Service.entities;

import java.util.List;

import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Question1 {
	private Long questionId;
	private String question;
	private Long quizId;
	

}

