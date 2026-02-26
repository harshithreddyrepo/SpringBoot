package com.telusko.SpringBoot02_1.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class SpringBoot implements Course {

	@Override
	public void getTheCourse() {
		System.out.println("SpringBoot course is purchased!");

	}

}
