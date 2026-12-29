package com.dell;

public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MoneyTransfer money=new MoneyTransfer();
		
		boolean status=money.transfer(200);
		System.out.println("status of transfer:"+status);

	}

}
