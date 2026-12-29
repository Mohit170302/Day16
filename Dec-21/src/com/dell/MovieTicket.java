package com.dell;

import com.hcl.TicketDiscount;

public class MovieTicket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		int quantity=Integer.parseInt(args[0]);
		TicketDiscount dis=new TicketDiscount();
		int finalFare=dis.doDiscount(quantity);
		System.out.println("fare for "+quantity+" tickets after discount is="+finalFare);
		
	}

}
