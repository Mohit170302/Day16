package com.hcl;

public class OrderBill {
	
	public static void bill(float finalAmmount,float deliveryCharges,float handlingFee ) {
		System.out.println("-----------Bill------------");
		System.out.println("Delivery Charges="+deliveryCharges);
		System.out.println("Handling Charges="+handlingFee);
		System.out.println("PlatformFee="+OrderCharges.platformFee);
		System.out.println("Total Bill="+finalAmmount);
	}

}
