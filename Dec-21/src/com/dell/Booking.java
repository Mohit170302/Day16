package com.dell;

import com.hcl.Discount;
  
public class Booking {

	public static void main(String[] args) {
	
		int price=Integer.parseInt(args[0]);
		
		Discount discount=new Discount();
		int finalPrice=discount.applyDiscount(price);//store the integer value return from applyDiscount method
		System.out.println("Fare "+price+" and after discount="+finalPrice);

		}

}
