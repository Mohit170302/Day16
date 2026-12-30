package com.google;

public class FixedDeposit {
	static int intrestRate;
	static int finalAmmount;

	public static  void fd(int fdAmmount, int year) {
		if (year >= 2 && year < 5) {
			intrestRate = 6;
		} else if (year >= 5 && year < 7) {
			intrestRate = 7;
		} else {
			intrestRate = 9;
		}

		finalAmmount = fdAmmount + (fdAmmount * intrestRate / 100) * year;

		System.out.println("Total ammount recieve after " + year + " years is:" + finalAmmount);
		System.out.println("------------------------------------------");

	}

}
