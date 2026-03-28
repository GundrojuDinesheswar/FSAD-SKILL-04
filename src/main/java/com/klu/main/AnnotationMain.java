package com.klu.main;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.klu.config.AppConfig;
import com.klu.model.Student;

public class AnnotationMain {

    @SuppressWarnings("resource")
	public static void main(String[] args) {

        Student s = new AnnotationConfigApplicationContext(AppConfig.class).getBean(Student.class);

        s.displayStudent();
    }
}