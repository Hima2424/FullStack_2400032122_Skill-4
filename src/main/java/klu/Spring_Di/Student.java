package klu.Spring_Di;

public class Student {

	private int studentId;
	private String name;
	private String course;
	private int year;

	// Constructor with all fields
	public Student(int studentId, String name, String course, int year) {
		this.studentId = studentId;
		this.name = name;
		this.course = course;
		this.year = year;
	}

	// Setter methods
	public void setCourse(String course) {
		this.course = course;
	}

	public void setYear(int year) {
		this.year = year;
	}

	// Display method
	public void display() {
		System.out.println("Student ID : " + studentId);
		System.out.println("Name       : " + name);
		System.out.println("Course     : " + course);
		System.out.println("Year       : " + year);
	}
}
