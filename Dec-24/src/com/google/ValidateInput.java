package com.google;

import java.util.Scanner;

public class ValidateInput {
	
	Scanner sc=new Scanner(System.in);
	
	public void validateInput(String input) {
		System.out.println("Enter name");
		
		while(!sc.hasNext(input)) {
			System.out.println("Invalid input.try again");
			sc.next();
		}
		
	}
	
	public void validateInput2() {
		System.out.println("Enter Age");
		while(!sc.hasNextInt()) {
			System.out.println("Invalid input.try again");
			sc.next();
		}
	}

}
