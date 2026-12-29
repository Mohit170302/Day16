package com.dell;

import java.util.Scanner;

public class PhonePayLogin {
	static String upiIds[] = { "testuser01@examplebank", "demo.rahul@examplebank", "sample.priya@examplebank",
			"amit.test@examplepay", "neha.demo@examplepay", "Mohit123@ybl", "shop.test@exampleupi",
			"merchant.demo@exampleupi", "kiran_sample@exampleupi", "dummy.user10@exampleupi" };

	public static void login() {
		String passward = "992900";
		Scanner sc = new Scanner(System.in);

		int count = 3;
		for (int j = 0; j < 3; j++) {
			System.out.println("Enter UPI ID:");
			String upiId = sc.nextLine();
			System.out.println("Enter Passward");
			String pin = sc.nextLine();

			for (int i = 0; i < upiIds.length; i++) {
				if (upiId.equals(upiIds[i]) && pin.equals(passward)) {
					System.out.println("Log in successful");
					TranscationOption.transaction();

					return;
				}
			}

				count--;
				System.err.println("You have " + count + " Log in attemp left");
			}
		
		System.out.println("Invalid user.");
		

	}
	
}


