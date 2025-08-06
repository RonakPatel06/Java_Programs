package com.ronak;

class Calculator{
	public Calculator(int a, int b) {
		int sum = a+b;
		System.out.println("Addition" + " " +  sum);
	}
	
	Calculator(int a, int b , boolean multiply) {
		int sum = a*b;
		System.out.println("Multiplication" + " " + sum);
	}
	Calculator(double a, double b) {
		double substraction = a-b;
		System.out.println("Substraction" + " " + substraction);
		
	}
}

public class Main_Calculator {
	
	public static void main(String[] args) {
		new Calculator(19, 121);
		Calculator obj1 = new Calculator(15, 12, true);
		Calculator obj2 = new Calculator(50.5, 20.5);
		
	}

}
