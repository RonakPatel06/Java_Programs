package com.ronak;

public class Demo {

	public static void main(String[] args) {
		
		try {
			int x = 2/0;
			
		} catch (ArithmeticException e) {
	        System.out.println("You Cannot / by Zero");
	        //Providing Alternative Solution To The Program 
		}

	}

}
