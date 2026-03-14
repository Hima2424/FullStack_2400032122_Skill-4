package klu.Spring_Di;

import org.springframework.stereotype.Component;

@Component
public class Address {

	private String city;
	private String state;

	public Address() {
		city = "Hyderabad";
		state = "Telangana";
	}

	public void display() {
		System.out.println("City : " + city);
		System.out.println("State : " + state);
	}
}