package com.google;

public class BankOperation {
	 static double bankBalance=2000;

	public static void deposit(double ammount) {
		bankBalance+=ammount;
		
	}
	
	public static double checkBalance() {
		return bankBalance;
	}

}
