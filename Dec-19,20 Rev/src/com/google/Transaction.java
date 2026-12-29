package com.google;

public class Transaction {
	int bankBalance=200000;
	
	public void txn(int ammount) {
		
		if(ammount>0 && ammount<=bankBalance) {
			bankBalance-=ammount;
			System.out.println("your ammount is succesfully tranfser");
			System.out.println("your bank balance is="+bankBalance);
		}else {
			System.out.println("your ammount is not transfered");
		}
	}

}
