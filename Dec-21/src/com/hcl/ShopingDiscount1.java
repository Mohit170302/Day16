package com.hcl;
   //calculate the discount on item final price
public class ShopingDiscount1 {
     int finalPrice=0;
	public int getDiscount(int ammount) {
		
		if(ammount>0 && ammount<=2000) {
			finalPrice=ammount;
		}
		else if(ammount>5000 && ammount<=10000) {
			finalPrice=ammount-(ammount*10/100);      //10%off
			
		}else {
			finalPrice=ammount-(ammount*20/100);   //20% off
			
		}
		return finalPrice;
	}
}
