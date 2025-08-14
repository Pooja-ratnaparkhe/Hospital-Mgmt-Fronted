package com.springcore.standalone.collection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.springcore.standalone.collection.Person;

public class Test {
	public static void main(String[] args) {
		
		ApplicationContext con = new ClassPathXmlApplicationContext(
				"com/springcore/standalone/collection/collecconfig.xml");
		
		Person person1 = con.getBean("person1", Person.class);
		System.out.println(person1);
		
		System.out.println("_______________");
		System.out.println(person1.getFeestructure());

	}

}
