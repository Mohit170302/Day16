package com.dell;
    
//check the max order quantity
public class MaxOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int minQuantity=2;
		int maxQuantity=6;
		int order=Integer.parseInt(args[0]);//string->integer conversion
		
		
		if((order>=minQuantity)&&(order<=maxQuantity)) { //Compare the order quantity with max order quantity limit
			System.out.println("you can place the order");
		}else {
			System.out.println("you cannot place the order");
			
		}
		if((order>=minQuantity)||(order<=maxQuantity)) { //Compare the order quantity with max order quantity limit
			System.out.println("you can place the order");
		}else {
			System.out.println("you cannot place the order");
			
		}
		
		

	}

}

