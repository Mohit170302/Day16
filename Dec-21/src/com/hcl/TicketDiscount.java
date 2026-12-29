package com.hcl;

public class TicketDiscount {
	int finalPrice=0;
	int perTicket=200;
	
	public int doDiscount(int quantity) {
		if(quantity>=1 && quantity<4) 
		{
			finalPrice=quantity*perTicket-(quantity*perTicket*10/100);//10%off
		}
		else if(quantity>4 && quantity<=8)
		{
			finalPrice=quantity*perTicket-(quantity*perTicket*40/100);//40%off
			
		}else 
		{
			finalPrice=quantity*perTicket-(quantity*perTicket*50/100);//50%off
		}
		return finalPrice;
	}

}
