package com.dell;

import java.util.Scanner;

public class FdIntrest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Ammount:");
		int ammount = sc.nextInt();
		System.out.println("Ammont recieved when fd is matured:" + intrest(ammount));

	}

	public static int intrest(int ammount) {
		int intrestRate = 0;
		int finalAmmount = 0;
		if (ammount > 10000 && ammount < 50000) {
			intrestRate = 5;
		} else if (ammount > 50000 && ammount < 100000) {
			intrestRate = 6;
		} else {
			intrestRate = 7;
		}
		finalAmmount = ammount + (ammount * intrestRate / 100);
		return finalAmmount;

	}

}
