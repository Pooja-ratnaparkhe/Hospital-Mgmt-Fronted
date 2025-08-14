package com.springcore.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractXmlApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		AbstractXmlApplicationContext context = new ClassPathXmlApplicationContext(
				"com/springcore/lifecycle/config1.xml");

		// registeringShutdownHook()
		context.registerShutdownHook();

		Samosa s1 = (Samosa) context.getBean("s1");
		System.out.println(s1);

		System.out.println("++++++++++++++");
		Pepsi p1 = (Pepsi) context.getBean("p1");
		System.out.println(p1);

	}

}
