package com.dell;

public class Order {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DiscountOnProduct product = new DiscountOnProduct();
		
		int finalPrice = product.discount(1000, 10);  //calling the method

		System.out.println("Product price after discount:" + finalPrice);

	}

}
