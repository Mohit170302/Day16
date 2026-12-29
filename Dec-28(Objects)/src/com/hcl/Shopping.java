package com.hcl;

public class Shopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bill user1 = new Bill("Mohit", 10000, 12000, "BTM");
		Bill user2 = new Bill("Rohit", 20000, 14000, "Hebble");
		user1.printBill();
		user2.printBill();

	}

}
