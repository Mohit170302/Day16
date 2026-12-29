package com.google;

import java.util.Scanner;

public class StringInput {
	Scanner sc=new Scanner(System.in);	
	public void validate(String input) {
		System.out.println("Enter valid String");
		while(!sc.hasNext(input)) {
			System.out.println("Invalid Input Try Again");
			sc.nextLine();
		}
	}

}
