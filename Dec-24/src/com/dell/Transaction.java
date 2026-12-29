package com.dell;

public class Transaction {

	static int BankBalance = 100000;
	

	public static void credit(int ammount) {
		 BankBalance+= ammount;
		System.out.println("Bank Balance after " + ammount + " credited is:" + BankBalance);

	}

	public static void debit(int ammount) {
		if(ammount<=BankBalance) {
		 BankBalance-=ammount;
		System.out.println("Bank Balance after " + ammount + " debited is:" + BankBalance );
		}else {
			System.err.println("Inufficient Balance");
			
		}

	}

}
