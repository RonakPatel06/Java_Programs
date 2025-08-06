package com.ronak;

import java.util.Scanner;

public class Name_Input {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			System.out.println("Enter Your Name");
		
			String name = sc.nextLine();
			System.out.println("Enter your phone number");
			long ph = sc.nextLong();
			
			System.out.println("your name is " + name);
			System.out.println("your number is " + ph);
            sc.close();
	}

}
