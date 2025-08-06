package com.ronak;

import java.util.Scanner;

public class Scanner_Name {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Name");
		String name = sc.nextLine();
		
		System.out.println("Enter Your Phone Number");
		long ph = sc.nextLong();
		
		System.out.println("Your Name Is" + " " + name);
		System.out.println("Your Number Is" + " " + ph);
		
	}

}
