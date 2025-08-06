package com.ronak;


class Cal{
	public void add(int a , int b) {
		int sum = a+b;
		System.out.println(sum);
		
	}
	public void add(int a, int b, int c) {
	int add = a+b+c;
	System.out.println(add);
	}
}
	
	
	public class SimplePolymorphism {
	public static void main(String[] args) {
		Cal c = new Cal();
		c.add(12, 28);
		c.add(20, 120, 50);
		

	}

}
