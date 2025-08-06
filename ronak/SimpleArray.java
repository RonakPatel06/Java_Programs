package com.ronak;

public class SimpleArray {

	public static void main(String[] args) {
		
		int[] numbers = { 10,20,30,40};
		String[] names = {"Prashik","Pranit","Atharva","Kedar"};
		System.out.println(numbers[1]);
		System.out.println(names[0]);
		
		for(int i =0; i< numbers.length;i++) {
			System.out.println(numbers[i] + " " + names[i]);  
		}
	      
	      
	}

}
