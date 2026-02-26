package com.telusko.SpringBoot02_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.telusko.SpringBoot02_1.service.Telusko;

@SpringBootApplication
public class SpringBoot021Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringBoot021Application.class, args);
		Telusko bean = container.getBean(Telusko.class);
		bean.getTheCourse();
	}

}
