package klu.Spring_Di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

	public static void main(String[] args) {

		ApplicationContext context =
				new ClassPathXmlApplicationContext("AplicationContext.xml");

		Student s = (Student) context.getBean("student");

		s.display();
	}
}
