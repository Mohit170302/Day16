package com.hcl;
//checks the order quantity availability
public class OrderAvailability {

	  int availability=10;
	  
	  public void validate(int quantity) {
		  if(quantity<=availability)        //checks the condition
		  {
			  System.out.println("Allowed to place order");
		  }
		  else {
			  System.err.println("We do not have enough order quantity");
		  }
	  }
}
