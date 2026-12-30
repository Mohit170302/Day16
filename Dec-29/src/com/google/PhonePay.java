package com.google;

//class for transaction like debit and credit
public class PhonePay {
	String name;
	String pin;
	int ammount;
	int bankBalance;

	PhonePay(String _name, String _pin, int _ammount, int _bankBalance) {
		this.name = _name;
		this.ammount = _ammount;
		this.pin = _pin;
		this.bankBalance = _bankBalance;
	}

	public void debit() {
		if (ammount <= bankBalance) {
			bankBalance -= ammount; // update bankBalance
			System.out.println("After debit the bank balance is:" + bankBalance);
		} else {
			System.err.println("Insufficient balance");
		}
	}

	public void credit() {
		bankBalance += ammount; // update bankBalance
		System.out.println("After credit the bank balance is:" + bankBalance);
	}

}
