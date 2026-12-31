package com.google;

public class Transaction {

	public static void credit(int ammount, int bankBalance) {
		bankBalance += ammount;
		System.out.println("Balance after credit of " + ammount + " is:" + bankBalance);
		System.out.println("------------------------------------------");

	}

	public static void debit(int ammount, int bankBalance) {
		if (ammount <= bankBalance) {
			bankBalance -= ammount;
			System.out.println("Balance after debit of " + ammount + " is:" + bankBalance);
			System.out.println("------------------------------------------");
		} else {
			System.err.println("insufficient balance");
			System.out.println("------------------------------------------");
		}

	}

}
