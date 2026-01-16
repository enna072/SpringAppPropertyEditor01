package com.enna.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.enna.beans.Employee;

public class Test {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("/com/enna/resources/applicationContext.xml");
		Employee e=(Employee)context.getBean("empBean");
		e.getEmployeeDetails();
	}
}
