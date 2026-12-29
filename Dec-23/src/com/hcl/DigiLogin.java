package com.hcl;

import java.util.Scanner;

public class DigiLogin {

	static Scanner sc = new Scanner(System.in);
	static int count = 5;
	static int pin;

	static String security;

	public static void pin() {
		for (int i = 0; i < 5; i++) {
			System.out.println("Enter pin:");
			pin = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter Security charector:");
			security = sc.nextLine();
              sc.nextLine();
			if (pin == 992900 && security.equals("Q")) {
				System.out.println("PIN match");
				DigiInfo.verifyAccess();
				return;
			} else {
				count--;

				System.err.println("Wrong Passward. " + count + " Attempt remain.Try Again");
			}
		}
	}
}
