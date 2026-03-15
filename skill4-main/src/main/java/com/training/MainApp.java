package com.training;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.training.model.Student;

public class MainApp {

public static void main(String[] args) {

ApplicationContext context =
new ClassPathXmlApplicationContext("applicationContext.xml");

Student student = context.getBean("student", Student.class);

student.displayStudent();

}

}