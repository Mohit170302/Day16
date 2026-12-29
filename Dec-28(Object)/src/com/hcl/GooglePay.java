package com.hcl;

public class GooglePay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GooglePayOperations user1 = new GooglePayOperations("Mohit", "Transfer", false);
		GooglePayOperations user2 = new GooglePayOperations("rohit", "check Bank balance", true);
		GooglePayOperations user3 = new GooglePayOperations("Vasu", "Recieve", true);
		
		user1.access();
		user2.access();
		user3.access();

	}

}
