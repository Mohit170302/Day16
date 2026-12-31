package com.google;

import com.google.driver.BankTransactions;

public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankTransactions t=new BankTransactions();
		t.txn1(10000, 100000, 5);
		t.txn2(20000, 200000, 10);

	}
public int txn3(int ammount,int bankBalance,int charges) {
		
		System.out.println("Present bank Balance:"+bankBalance);
		System.out.println("Ammount credited:"+ammount);
		int totalBankBalance=bankBalance+ammount-charges;
		System.out.println("Final Bank Balance:"+totalBankBalance);
		System.out.println("----------------------------------------------");
		return totalBankBalance;

}
}
