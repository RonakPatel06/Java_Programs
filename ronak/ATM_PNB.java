package com.ronak;

interface ATM1 {
	abstract void checkbalance();
	
}

class machine implements ATM1{

	public void checkbalance() {
		System.out.println("Check Balance Code");
		
	}
}
public class ATM_PNB {

	public static void main(String[] args) {
		machine M = new machine();
		M.checkbalance();
	}

}
