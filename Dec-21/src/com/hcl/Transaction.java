package com.hcl;

public class Transaction {
	
	int bankBalance=100000;
	
	public  void txn(int ammount) {
		 if(ammount<=bankBalance)
		   {
		if(ammount>=10000 && ammount<=20000) 
		  {
			bankBalance-=ammount-(ammount*5/100);
					System.out.println("your final bank balance is"+bankBalance);
		}
		else if(ammount>20000 && ammount<=40000)
		   {
			bankBalance-=ammount-(ammount*7/100);
					System.out.println("your final bank balance is"+bankBalance);
	}else {
			bankBalance-=ammount-(ammount*10/100);
					System.out.println("your final bank balance is"+bankBalance);
	}
		
		 }else
		    {
			 System.out.println("Insufficient balance");
		    }

}
}
