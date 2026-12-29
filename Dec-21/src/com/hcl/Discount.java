package com.hcl;

// for calculate the ticket price after discount
public class Discount {
	int finalPrice;
	
	public int applyDiscount(int ammount) {
		if(ammount>0 && ammount<=5000) 
		{
			finalPrice=ammount;
		}
		else if(ammount>5000 && ammount<=10000)
		{
			finalPrice=ammount-(ammount*5/100);
		}
		else if(ammount>10000 && ammount<=100000) {
			finalPrice=ammount-(ammount*10/100);
		}
		else
		{
			finalPrice=ammount-(ammount*50/100);
		}
		return finalPrice;
	}

}
