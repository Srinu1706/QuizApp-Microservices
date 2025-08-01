package com.Quiz.DAO;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Quiz.model.Quiz;

public interface  QuizDao  extends JpaRepository<Quiz,Integer>{

}
