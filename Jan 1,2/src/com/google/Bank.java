package com.google;

public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FixedDeposit user1 = new FixedDeposit("Mohit", 10000, 3);
		FixedDeposit user2 = new FixedDeposit("sonu", 20000, 5);
		FixedDeposit user3 = new FixedDeposit("karan", 30000, 7);

		user1.fd();
		user2.fd();
		user3.fd();

	}

}
