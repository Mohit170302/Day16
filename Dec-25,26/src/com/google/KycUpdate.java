package com.google;

import java.util.Scanner;

//taking personal details for kyc
public class KycUpdate {

	public static void kyc() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Full Name:");
		String name = sc.nextLine();
		System.out.println("Enter Account number");
		long accountNum = sc.nextLong();
		sc.nextLine();
		System.out.println("Enter Adhaar number:");
		int adhaar = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Pan Card Details:");
		String panCard = sc.nextLine();
		System.out.println("Enter Mobile number:");
		long mobileNum = sc.nextLong();
		sc.nextLine();
		System.out.println("Enter otp recieved on mobile number:");
		sc.nextInt();
		sc.nextLine();
		//sc.close();

		System.out.println("===============KYC DETAILS============");
		System.out.println("Name:" + name);
		System.out.println("Account Number:" + accountNum);
		System.out.println("Adhaar Number:" + adhaar);
		System.out.println("Pan Card:" + panCard);
		System.out.println("Mobile Number:" + mobileNum);
		System.out.println("KYC updated");

	}

}
