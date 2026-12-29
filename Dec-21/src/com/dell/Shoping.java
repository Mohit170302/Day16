package com.dell;

import com.hcl.ShopingDiscount1;

public class Shoping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ammount=Integer.parseInt(args[0]);
		
		ShopingDiscount1 dis=new ShopingDiscount1();
		int price=dis.getDiscount(ammount);
		System.out.println("Final price after discount:"+price);

	}

}
