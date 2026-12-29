package com.google;

//calculate the amount of fd after maturity
public class FixedDeposit {

	public static void fd(long ammount, int years) {
		int intrest = 0;
		long finalAmmount = 0;
		if (years > 1 && years < 3) {
			intrest = 5;
			finalAmmount = ammount + ammount * intrest / 100; // calculate final amount
		} else if (years > 3 && years < 5) {
			intrest = 7;
			finalAmmount = ammount + ammount * intrest / 100; // calculate final amount
		} else {
			finalAmmount = ammount * 2;
		}
		

		System.out.println("You get fd ammount after maturity=" + finalAmmount);

	}

}
