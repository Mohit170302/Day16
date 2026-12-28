package com.hcl;
// this class show the credit and debit in bank account
public class BankTransaction {
	int bankBalance=100000;
	int serviceCharge=20;
	
	BankNotification b=new BankNotification();
	
	public void credit(int ammount) {
		bankBalance=bankBalance+ammount-serviceCharge; //ammount add to bank Balance
		b.creditNoti(ammount,bankBalance);
		
	}
	
	public void debit(int ammount) {
		bankBalance=bankBalance-ammount-serviceCharge; //ammount is debit from bank Balance
		b.debitNoti(ammount, bankBalance);
	}

	
			

}