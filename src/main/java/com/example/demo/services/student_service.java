package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.student;
import com.example.demo.repository.student_repository;

@Service
public class student_service {
@Autowired
student_repository repo;
  public String studentaddedto(student s) {
	  repo.save(s);
	   return "successful";
	   
  }
}
