package com.ronak;

class Father{
	public void Car() {
		System.out.println("BWM");
	}
}

class child extends Father{
	
}

public class Single_Inheritance {
	
	public static void main(String[] args) {

		child obj = new child();
		obj.Car();
	}

	
}
