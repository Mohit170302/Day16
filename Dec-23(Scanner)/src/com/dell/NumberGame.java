package com.dell;

import java.util.Scanner;

public class NumberGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int luckyNumber = 33;
		int chances = 5;
		int userNumber = 0;

		System.out.println("Enter Your number:");
		for (int i = 0; i < 5; i++) {
			userNumber = sc.nextInt();

			if (userNumber != luckyNumber) {
				chances--;
				System.err.println("Try again. " + chances + " Attempt left!");

			} else {
				System.out.println("Congratulation you win!!!!");
			}
		}
		sc.close();

	}

}
