package com.springecore.javaconfig;

import org.springframework.context.annotation.ClassPathBeanDefinitionScanner;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DemoMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context =new ClassPathXmlApplicationContext("com/springecore/javaconfig/config.xml");
		
		Student student =context.getBean("firststudent",Student.class);
		System.out.println(student);
		context.close();
		
	}

}
