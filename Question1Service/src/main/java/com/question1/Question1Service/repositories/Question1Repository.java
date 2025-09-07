package com.question1.Question1Service.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.question1.Question1Service.entities.Question1;

@Repository
public interface Question1Repository extends JpaRepository<Question1, Long>{
	List<Question1> findByQuizId(Long quizId);
}
