package com.ronak;

public class ImmutableString {
	
	String name = "Ronak";

	public void print() {
		System.out.println(name);
		System.out.println(name.concat(" " + "Patel"));
	}
	public static void main(String[] args) {
		
		ImmutableString IM = new ImmutableString();
		IM.print();
	}

}
