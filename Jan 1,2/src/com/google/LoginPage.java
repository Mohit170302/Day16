package com.google;

public class LoginPage {
	public static void login(String name, int pin) {

		if (name.equals("Mohit@123") && pin == 323211) {
			System.out.println("Succesfully login");
		} else {
			System.err.println("Invalid Try Again");
		}

	}
}
