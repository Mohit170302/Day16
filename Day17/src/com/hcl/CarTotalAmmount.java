package com.hcl;
 
//calculate the final ammount for car with all charges
public class CarTotalAmmount {

	 
	int rtoAmmount;
	int insurenceAmmount;
	int finalPrice;
	
	public void rto(int ammount) {
	 rtoAmmount =ammount*18/100;   //cal the rto charges
	 System.out.println("On your car the RTO charges is:"+rtoAmmount);
	insurence(ammount);
	}
	public void insurence(int ammount) {
		insurenceAmmount =ammount*5/100; //cal. the insurence cost
		System.out.println("On your car the insurence charges is:"+insurenceAmmount);
		price(ammount);
	}
	public void price(int ammount) {
		
		 finalPrice=rtoAmmount+insurenceAmmount+ammount;   //cal final Cost by adding all the charge and car ammount
		System.out.println("Yor Final ammout after adding all the charges and car base price is:"+finalPrice);

		
	}
	

}
