package com.hcl;
//suggest the bank account type
public class AccountType {
	
	public void account(int amount,int txn) {
		int minAccountBal=3000;
		int maxDailyTxn=100000;
		
		if(amount>=minAccountBal && txn>=maxDailyTxn) { //comparing its requirement for best suggestion
			System.out.println("acc to you currrent account is bestChoice");
		}else {
			System.out.println("acc to you saving account is bestChoice");
		}
		
	}

}
