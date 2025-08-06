package com.ronak;

class Animal {
    public void eat() {
		System.out.println("Animal can Eat");
	}
}

class Cat extends Animal{
	public void Meow() {
		System.out.println("Meowwwwww");
	}
}

class Kitten extends Cat{
	public void jump() {
		System.out.println("Jump like rabbit");
	}

public class Multilevel_Inheritance {

	public static void main(String[] args) {
		Kitten k = new Kitten();
		k.eat();
		k.Meow();
		k.jump();
	}
}
}


