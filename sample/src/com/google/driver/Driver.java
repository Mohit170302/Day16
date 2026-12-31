package com.google.driver;

public class Driver {
	 
	public void placeOrder(String name,int price,String address,int gst) {
	System.out.println("Product name:"+name);
	
	int finalPrice=price+price*gst/100;
	
	System.out.println("Final price:"+finalPrice);
	System.out.println("Adress:"+address);

	

}
}
