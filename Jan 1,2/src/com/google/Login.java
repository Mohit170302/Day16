package com.google;

import java.util.Scanner;

public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter user name:");
		String userName=sc.nextLine();
		System.out.println("Enter pin:");
		int pin=sc.nextInt();
		sc.nextLine();
		
		LoginPage.login(userName, pin);
		
		

	}

}
