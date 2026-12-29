package com.hcl;

public class Verification {
      
	static boolean isVerify;
	
	public static void verify(int pin,char c,String userName) {
	
		//check the username that provided by user 
	if(userName.equals("Mohit@123"))  //use .equals becz string pass by argument has different reference
	    {
		
		if(pin==454545 && c=='P') 
		{
			isVerify=true;
			PersonalDetails.details(isVerify);//pass isVerify to details
		} 
		  else 
		   {
			System.err.println("pin and serucity charector not match");
		    }
	          } 
	           else {
	                 	System.err.println("Invalid Username");
	                }
}
}
