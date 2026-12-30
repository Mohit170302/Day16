package com.google;

public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Operations user1=new Operations("Mohit","Loan", 100000);
		
		Operations user2=new Operations("Vasu","Saving","Credit", 1000, 20000);
				
		Operations user3=new Operations("Rohan","Saving","Debit", 1000, 12000);
		
		Operations user4=new Operations("Virat","FD", 20000, 3);
		
		user1.operations();
		user2.operations();
		user3.operations();
		user4.operations();

	}

}
