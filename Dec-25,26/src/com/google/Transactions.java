package com.google;
//calculate bank balance after credit or debit
public class Transactions {
	static int accountBalance = 100000;

	public static void credit(int ammount) {
		accountBalance += ammount;            //update bank balance
		System.out.println("Balance after credit of RS " + ammount + " is:" + accountBalance);
	}

	public static void debit(int ammount) {
		if (accountBalance > 0 && ammount<=accountBalance) {
			accountBalance -= ammount;          //update bank balance
			System.out.println("Balance after debit of RS " + ammount + " is:" + accountBalance);
		}else {
			System.err.println("Insufficient Balance");
		}
	}
	
	public static void showBalance() {
		System.out.println("Your current bank balance is:"+accountBalance);
	}

}
