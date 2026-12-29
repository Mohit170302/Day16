
package com.dell;

import java.util.Scanner;

public class TranscationOption {
	

	public static void transaction() {
		Scanner sc = new Scanner(System.in);
		
		while(true) {
		System.out.println("Enter what operation you want to do");
		String transaction = sc.nextLine();

		if (transaction.equals("Transfer")) {
			System.out.println("Enter Ammount");
			int ammount = sc.nextInt();
			sc.nextLine();
			Transaction.debit(ammount);
		}
		if (transaction.equals("Recieve")) {
			System.out.println("Enter Ammount");
			int ammount = sc.nextInt();
			sc.nextLine();
			Transaction.credit(ammount);
		}
		
		
		}
		

	}

}
