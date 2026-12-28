package com.dell;

import com.hcl.Transaction;

public class GooglePay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Transaction t=new Transaction();
		t.txn();

	}
	public void message(boolean b) {
		if(b==true) {
			System.out.println("your transaction is sucessfully processed");
		}else {
			System.out.println("your transaction is failed");
		}
		
	}

}
