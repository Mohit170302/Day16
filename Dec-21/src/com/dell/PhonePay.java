package com.dell;

import com.hcl.Transaction;

public class PhonePay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ammount=Integer.parseInt(args[0]);
		
		Transaction t=new Transaction();
		t.txn(ammount);

	}

}
