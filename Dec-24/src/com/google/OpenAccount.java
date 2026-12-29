package com.google;

import java.util.Scanner;

public class OpenAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		accountDetails();

	}

	public static void accountDetails() {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter name:");
		String name=sc.nextLine();
		
		System.out.println("Enter Age:");
		int age=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Pan number:");
		String panNumber=sc.nextLine();
		
		System.out.println("Enter Account type:");
		String type=sc.nextLine();
		
		System.out.println("Enter mobile number:");
		long mobileNum=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Address:");
		String address=sc.nextLine();
		
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Pan Number:"+panNumber);
		System.out.println("Account type::"+type);
		System.out.println("Mobile Number:"+mobileNum);
		System.out.println("Address:"+address);
		

		
	}

}
