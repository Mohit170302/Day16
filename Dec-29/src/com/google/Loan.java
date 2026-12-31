package com.google;

public class Loan {
	static int intrestRate;
	static int finalAmmount;

	public static void loan(int loanAmmount) {
		if (loanAmmount >= 2 && loanAmmount < 5) {
			intrestRate = 6;
		} else if (loanAmmount >= 5 && loanAmmount < 7) {
			intrestRate = 7;
		} else {
			intrestRate = 9;
		}

		finalAmmount = loanAmmount + (loanAmmount * intrestRate / 100);

		System.out.println("Total ammount to be paid to full fill the loan is:" + finalAmmount);
		System.out.println("------------------------------------------");

	}

}
