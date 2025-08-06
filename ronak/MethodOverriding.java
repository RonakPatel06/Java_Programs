package com.ronak;

class A1{
	void sound() {
		System.out.println("Animal Makes Sound");
	}
}

class Cats extends A1 {
	void sound() {
		System.out.println("Meow");
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		A1 A = new Cats();
		A.sound();

	}

}
