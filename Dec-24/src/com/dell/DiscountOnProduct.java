package com.dell;

//calculate the discount on the product
public class DiscountOnProduct {

	public int discount(int ammount, int discount) {
		int discountedPrice = 0;
		
		if (ammount >= 1000)
		      {
               //calculate the discounted price
		     	discountedPrice = ammount - (ammount * discount / 100);
			    System.out.println("You are eligible for " + discount + "% discount on product.");
		    } else 
		      {
			     discountedPrice = ammount;
			     System.out.println("Not eligible for discount on product");
		     }

		return discountedPrice;
	}

}
