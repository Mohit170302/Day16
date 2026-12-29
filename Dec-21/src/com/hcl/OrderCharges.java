package com.hcl;
//Calculate the charges according to order amount
public class OrderCharges {
	float deliveryCharge=0.0f;
	float handlingCharge=0.0f;
	static int platformFee=9;
	float finalPrice=0;
	
	
	public void charges(int ammount) {
		
		if(ammount>0 && ammount<99) 
		{
			deliveryCharge=ammount*10/100f;     //10%off
			handlingCharge=ammount*5/100f;        //5%off
			
		}
		else if(ammount>=99 && ammount<=399)
		{
			deliveryCharge=ammount*5/100f;        //5%off
			handlingCharge=ammount*2/100f;         //2%off
			
		}
		else{
			deliveryCharge=0;
			handlingCharge=0;
		}
		finalPrice=ammount+deliveryCharge+handlingCharge+platformFee;
		
		OrderBill.bill(finalPrice, deliveryCharge, handlingCharge);
		
			
		
	}

}
