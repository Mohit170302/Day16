package com.dell;

import com.hcl.AccountType;

public class OpeningBankAcc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     AccountType t=new AccountType();
     int ammount=Integer.parseInt(args[0]);
     int txn=Integer.parseInt(args[1]);
     t.account(ammount, txn);
	}

}
