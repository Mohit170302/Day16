package com.hcl;

//this class shows the notification of transaction
public class BankNotification {
	  //user get notification for credit 
	public void creditNoti(int ammount,int balance) {
		System.out.println("you account is credited of amount "+ammount+",now your final Bank Balance is "+balance);
	}
	//user get notification for debit 
	public void debitNoti(int ammount,int balance) {
		System.out.println("you account is debited of amount "+ammount+",now your final Bank Balance is "+balance);
	}
	
	

}
