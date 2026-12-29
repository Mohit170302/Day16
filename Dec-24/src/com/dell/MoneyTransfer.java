package com.dell;

public class MoneyTransfer {

	int bankBalance = 10000;
	boolean isMoneyTransfer;

	public boolean transfer(int ammount) {
		if (ammount > 0 && bankBalance >= ammount) {
			bankBalance -= ammount;
			isMoneyTransfer = true;
			System.out.println("Transfered ammount:"+ammount);
			System.out.println("After transfer available bank balance is:" + bankBalance);
		} else {
			System.out.println("Invalid");
		}
		return isMoneyTransfer;

	}

}
