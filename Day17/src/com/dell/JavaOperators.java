package com.dell;
 // test the functions of operators
public class JavaOperators {

	public static void main(String[] args) {
        
		int ammountTransfer=100;  //amount to be transfered
		int bankBalance=200;
		int finalBankBalanc=bankBalance-ammountTransfer;
		
		// comparing the values 
		if(ammountTransfer<=bankBalance) 
		{
			System.out.println("you can transfer the ammount");
			
		}else {
			System.out.println("insufficient balance");
		}
	
	
	if(finalBankBalanc==100) //here finalBankBalance check the value is equal to 100 or not
	{
		System.out.println("Your ammount us succesfully transfer");
	}else {
		System.out.println("transfer Failed");
	}

}
}
