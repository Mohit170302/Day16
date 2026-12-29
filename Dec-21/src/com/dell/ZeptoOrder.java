package com.dell;

import com.hcl.OrderCharges;

public class ZeptoOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ammount=Integer.parseInt(args[0]);
		OrderCharges order=new OrderCharges();
		order.charges(ammount);

	}

}
