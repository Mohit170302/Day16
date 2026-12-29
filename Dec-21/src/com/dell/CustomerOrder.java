package com.dell;

import com.hcl.OrderAvailability;
 //class to order the product
public class CustomerOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int quantity=Integer.parseInt(args[0]);
		OrderAvailability order=new OrderAvailability();
		order.validate(quantity);                           //calling method using object
		

	}

}
