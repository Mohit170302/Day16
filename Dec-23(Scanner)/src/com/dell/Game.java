package com.dell;

import java.util.Scanner;

public class Game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int luckyNumber = 12;
		int numberByUser = 0;
		Scanner sc = new Scanner(System.in);

		while (luckyNumber != numberByUser) {
			System.out.println("Please enter the number:");
			numberByUser = sc.nextInt();

			if (luckyNumber == numberByUser) {
				System.out.println("Congratulation you win!!!!");
			} else {
				System.err.println("Better luck next time");
			}
		}
		sc.close();

	}

}
