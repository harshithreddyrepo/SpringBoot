package com.telusko.SpringBoot02_1.service;

import org.springframework.stereotype.Service;

@Service
public class Hibernate implements Course {

	@Override
	public void getTheCourse() {
		System.out.println("Hibernate course is purchased!");
  }

}
