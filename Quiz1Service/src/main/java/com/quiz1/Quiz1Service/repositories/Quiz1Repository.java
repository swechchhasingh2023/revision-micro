package com.quiz1.Quiz1Service.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quiz1.Quiz1Service.entities.Quiz1;

@Repository
public interface Quiz1Repository extends JpaRepository<Quiz1, Long> {

}
