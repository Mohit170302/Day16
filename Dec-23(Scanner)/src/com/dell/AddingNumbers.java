package com.dell;

import java.util.Scanner;
//adding number given by user
public class AddingNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		int sum = 0;
		System.out.println("Enter the number:");
		for (int i = 0; i < 5; i++) {
			int num = sc.nextInt();
			sum += num;     //adding the number

		}
		System.out.println("After adding all the number the sum is:" + sum);
		sc.close();
	}

}
