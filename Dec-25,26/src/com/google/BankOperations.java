package com.google;

import java.util.Scanner;

//class for perform different different bank operations
public class BankOperations {
	Scanner sc = new Scanner(System.in);

	public void operations() {
		while (true) {
			System.out.println("Enter operation to perform");
			String input = sc.nextLine();
			if (input.equals("Credit")) {
				System.out.println("Enter Ammount");
				int ammount = sc.nextInt();
				sc.nextLine();
				Transactions.credit(ammount); // method calling by class name

			} else if (input.equals("Debit")) {
				System.out.println("Enter Ammount");
				int ammount = sc.nextInt();
				sc.nextLine();
				Transactions.debit(ammount); // method calling by class name

			} else if (input.equals("Show Bank Balance")) {
				Transactions.showBalance();

			} else if (input.equals("FD")) {
				System.out.println("Enter Ammount:");
				long ammount = sc.nextLong();
				sc.nextLine();
				System.out.println("Enter number of years for fd:");
				int years = sc.nextInt();
				sc.nextLine();
				FixedDeposit.fd(ammount, years); // method calling by class name

			} else if (input.equals("KYC")) {
				KycUpdate.kyc(); // method calling by class name

			} else if (input.equals("Exit")) {
				break;                             //Exit from loop
				
			} else {
				System.err.println("Enter correct operation");
			}
		}
	}

}
