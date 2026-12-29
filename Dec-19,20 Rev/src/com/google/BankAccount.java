package com.google;
/**
 * shows the bank account details where having instance variable-
 * -as name,balance and static variable as intrestRate
 */
public class BankAccount {
	String name;
	int balance;
	static float intrestRate=5.5f;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount b=new BankAccount();
		b.user1();           //calling method using object
		b.user2();

	}
	public void user1() {
		name="Mohit";
		balance=10000;
		float finalBalance=balance+balance*intrestRate/100;
		System.out.println("name="+name);
		System.out.println("Fianl balance="+finalBalance);
		
		
	}
	public void user2() {
		name="Rohit";
		balance=20000;
		float finalBalance=balance+balance*intrestRate/100;
		System.out.println("name="+name);
		System.out.println("Fianl balance="+finalBalance);
		
		
	}
	

}
