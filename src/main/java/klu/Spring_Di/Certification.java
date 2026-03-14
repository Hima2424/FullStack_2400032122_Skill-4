package klu.Spring_Di;

import org.springframework.stereotype.Component;

@Component
public class Certification {

	private int id;
	private String name;
	private String dateOfCompletion;

	public Certification() {
		id = 201;
		name = "Java Programming";
		dateOfCompletion = "10-03-2026";
	}

	public void displayCertification() {
		System.out.println("Certification ID : " + id);
		System.out.println("Certification Name : " + name);
		System.out.println("Date Of Completion : " + dateOfCompletion);
	}
}