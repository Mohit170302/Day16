package com.hcl;

import com.dell.GooglePay;

public class Transaction {
	String name="Mohit";
	String upiId="39487037@ybl";
	int ammount=10000;
	int bankBalance=50000;
	int finalBankBal=bankBalance-ammount;
	boolean isTxnSucess;
	
	public void txn() {
		System.out.println("Name:"+name);
		System.out.println("UPi ID:"+upiId);
		System.out.println("Transaction Ammount:"+ammount);
		
		if(finalBankBal==40000) {
			GooglePay g=new GooglePay();
			g.message(!isTxnSucess);
			System.out.println("Final Bank balance:"+finalBankBal);
			
		}else {
			System.out.println("your transaction is failed");
		}
	}

}
