package com.google;

public class FixedDeposit {
	String name;
	int ammount;
	int year;

	public FixedDeposit(String _name, int _ammount, int _year) {
		this.name = _name;
		this.ammount = _ammount;
		this.year = _year;
	}

	public void fd() {
		int fdRate = 0;
		int finalAmmount = 0;
		if (year > 1 && year < 3) {
			fdRate = 5;
		} else if (year > 3 && year < 5) {
			fdRate = 6;
		} else {
			fdRate = 7;
		}
		finalAmmount = ammount + (ammount * fdRate / 100) * year;
		System.out.println("Name:"+name);
		System.out.println("final Ammount:" + finalAmmount);
		System.out.println("--------------------------------");

	}

}
