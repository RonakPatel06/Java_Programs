package com.ronak;

class Parent {
	void car() {
		System.out.println("Bmw");
	}
}

class Son extends Parent {
	void car() {
		super.car();
		System.out.println("Mercedes");
	}
}

public class KeySuper {

	public static void main(String[] args) {
		Son s = new Son();
		s.car();
	}

}
