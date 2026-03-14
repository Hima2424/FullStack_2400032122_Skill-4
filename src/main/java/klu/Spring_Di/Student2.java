package klu.Spring_Di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student2 {

	private int id;
	private String name;
	private String gender;

	@Autowired
	private Certification certification;

	public Student2() {
		id = 101;
		name = "Chaitra";
		gender = "Female";
	}

	public void display() {

		System.out.println("Student ID : " + id);
		System.out.println("Student Name : " + name);
		System.out.println("Gender : " + gender);

		certification.displayCertification();
	}
}