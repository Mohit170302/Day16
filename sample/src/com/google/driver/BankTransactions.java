package com.google.driver;

import com.google.Bank;

public class BankTransactions {
	
	public void txn1(int ammount,int bankBalance,int charges) {
		
		System.out.println("Present bank Balance:"+bankBalance);
		System.out.println("Ammount credited:"+ammount);
		int totalBankBalance=bankBalance+ammount-charges;
		System.out.println("Final Bank Balance:"+totalBankBalance);
		System.out.println("----------------------------------------------");
	}
public void txn2(int ammount,int bankBalance,int charges) {
	Bank b=new Bank();
	      int finalAmmount=b.txn3(200000, 5000000, 10);

		
		System.out.println("Present bank Balance:"+bankBalance);
		System.out.println("Ammount credited:"+ammount);
		System.out.println("Extra Ammount credited:"+finalAmmount);
		int totalBankBalance=bankBalance+ammount+finalAmmount-charges;
		System.out.println("Final Bank Balance:"+totalBankBalance);
	

}
}
