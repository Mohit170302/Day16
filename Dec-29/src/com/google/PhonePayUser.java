package com.google;

public class PhonePayUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PhonePay user1=new PhonePay("Mohit","Hello@123", 1000,20000);
		PhonePay user2=new PhonePay("Rohit","Hii@123", 200,40000);
		
		user1.credit();
		user2.debit();
		

	}

}
