package com.telusko.SpringBoot02_1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
@Service
public class Telusko {

	@Autowired
	@Qualifier("hibernate")
	private Course course;
	
	public void getTheCourse() {
		course.getTheCourse();
	}
	
}
