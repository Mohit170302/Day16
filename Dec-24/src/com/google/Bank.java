package com.google;

import java.util.Scanner;

public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the ammount");
		double ammount=sc.nextInt();
		BankOperation.deposit(ammount);
		
		double balance=BankOperation.checkBalance();
		System.out.println("Bank balance is:"+balance);
		sc.close();

	}

}
