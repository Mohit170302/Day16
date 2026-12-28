package com.dell;

import com.hcl.LoanForCar;
 //for buying car giving required details
public class BuyingCar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int userAge=Integer.parseInt(args[0]);
		int userCs=Integer.parseInt(args[1]);
		int budget=Integer.parseInt(args[2]);
		
		LoanForCar customer=new LoanForCar();  //object of other to access its methods
		
		customer.eligibility(userAge, userCs, budget); //calling method
		
		

	}

}
