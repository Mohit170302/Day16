package com.hcl;

public class ShopingDiscount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int userShopingValue =Integer.parseInt(args[0]);
		boolean isHavingCoupon=Boolean.parseBoolean(args[1]);
        int discount=30;
        int minShopping=14000;
        int finalBill;
        
        if((userShopingValue>=minShopping || isHavingCoupon==true)) 
        {
        	finalBill=userShopingValue-userShopingValue*discount/100;
        	System.out.println("You are eligible for discount and finalBill is:"+finalBill);
        }else 
        {
        	System.out.println("You are not eligible for discount and finalBill is:"+userShopingValue);
        	
        }
	}

}
