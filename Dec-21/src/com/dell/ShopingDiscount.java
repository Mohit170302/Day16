package com.dell;

import com.hcl.CouponDiscount;
// class for call the method and having user dynamic input
public class ShopingDiscount {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean isCoupon=true;
		int couponAmmount=Integer.parseInt(args[0]);
		int ammount=Integer.parseInt(args[1]);
		
		CouponDiscount dis=new CouponDiscount();
		int fare=dis.discount(isCoupon, couponAmmount, ammount);  //call the method by using object and pass the argument
     System.out.println("Final price after off="+fare);
	}

}
