package klu.Spring_Di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Employee {

	private int id;
	private String name;
	private Address addr;

	public Employee() {
		id = 101;
		name = "Chaitra";
	}

	@Autowired
	public void setAddr(Address addr) {
		this.addr = addr;
	}

	public void display() {
		System.out.println("Employee ID : " + id);
		System.out.println("Employee Name : " + name);
		addr.display();
	}
}