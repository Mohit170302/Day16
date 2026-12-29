package com.google;
/**
 * when we want to use the instance variable in static method 
 * we need to create the object in static method
 * 
 * in non static method we use static variable directly
 */
public class BankDetails {
	
	String name;
	String mail;
	static int id;
	static int accountNumber;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankDetails d=new BankDetails();
		d.name="Mohit";
		d.mail="mohit123";
		System.out.println("Name="+d.name);
		System.out.println("mail="+d.mail);
		d.detail();
		
		

	}
	public void detail() {
		id=134444;
		accountNumber=13094807;
		System.out.println("id="+id);
		System.out.println("account number="+accountNumber);
	}
	

}
