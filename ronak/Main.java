package com.ronak;

class Person{
	String name;
	int age;
	
	public void displayDetails() {
		System.out.println("Name" + " " + name);
		System.out.println("Age" + " " + age);
	}
}

class Student extends Person{
	String studentID;
	
	public void displayStudentInfo() {
		
		displayDetails();
		
		System.out.println("Student ID" + " " + studentID);
		
	}
}

public class Main {

	public static void main(String[] args) {
		
		Student obj = new Student(); {
		obj.name = "Sujal";
		obj.age = 19;
		obj.studentID = "DY 12";
		obj.displayStudentInfo();
			
			
		}
				

	}

}
