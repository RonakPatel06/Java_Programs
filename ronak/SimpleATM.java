package com.ronak;

abstract class ATM{
	abstract void checkBalance();
	abstract void withdrawCash(double amount);
	abstract void depositeCash(double amount);	
}

class BankATM extends ATM {
	private double Balance = 10000.0;
	
	public void checkbalance() {
		
			
	}
	public void withdrawCash(double amount) { 
		if (amount>Balance) {
			System.out.println("Insufficient Balance");
		}else {
			Balance -= amount;
			System.out.println("withdrawl of $ " + amount + "succcessful");
		}
		
	}
	void deposite(double amount) {
		
	}
	
	void depositeCash(double amount) {
		System.out.println("Deposited" + " " + amount + " " + "successfully");
		
	}
	void checkBalance() {
		System.out.println("Your Current Balance is :" + Balance);
		
	}
	
}

public class SimpleATM {

	public static void main(String[] args) {
		ATM obj = new BankATM();
		obj.checkBalance();
		obj.withdrawCash(1500);
		obj.depositeCash(10000);
		obj.checkBalance();
	}

}
