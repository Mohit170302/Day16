package com.hcl;

public class Bank {
	public static void main(String[] args) {
		ApplyLoan customer1=new ApplyLoan("Mohit","Saving", 100000, 3);
		ApplyLoan customer2=new ApplyLoan("Rohit","Current", 200000, 2);
		ApplyLoan customer3=new ApplyLoan("Rahul","Saving", 300000, 1);
		ApplyLoan customer4=new ApplyLoan("vasu","Current", 400000, 4);
		
		customer1.loan();
		customer2.loan();
		customer3.loan();
		customer4.loan();
	}
	

}
