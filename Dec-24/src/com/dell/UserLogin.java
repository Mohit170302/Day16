package com.dell;

import java.util.Scanner;

public class UserLogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter user name:");
		String name = sc.nextLine();
		System.out.println("Enter Passward:");
		String passward = sc.nextLine();

		boolean status = UserLogin.details(name, passward);
		System.out.println("Status:" + status);

	}

	static boolean details(String userName, String passward) {
		boolean isLogedIn = false;

		if (userName.equals("Mohit@123") && passward.equals("223344")) {
			System.out.println("Log in succesfully");
			isLogedIn = true;

		} else {
			System.out.println("Invalid user");
		}
		return isLogedIn;
	}

}
