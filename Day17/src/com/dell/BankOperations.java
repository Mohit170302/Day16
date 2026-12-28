package com.dell;

import com.hcl.BankTransaction;

//having details about transaction in bank Account
public class BankOperations {
      
	//control the daily transaction  operations in bank
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int userAmmount=Integer.parseInt(args[0]);
		BankTransaction txn=new BankTransaction();
		txn.credit(userAmmount);
		txn.debit(userAmmount);
		

	}

}
