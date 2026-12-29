package com.google;

import java.util.Scanner;

public class IntegerInput {
	
	public static void verify() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		while(!sc.hasNextInt()) {
			System.out.println("Invalid input Try again");
			sc.nextLine();
		}
		sc.close();
	}

}
