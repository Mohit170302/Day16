package com.hcl;

//printing personal details
public class PersonalDetails {    
         
	public static void details(boolean verify) {
		 String name="MOHIT PRAJAPAT";
         byte age=25;
         long mobileNum=123456789;
         long adharNumber=783745182;
         String panNumber="FNQP344J";
         long accountNumber=292929283;
         String adddress="BTM";
		if(verify==true) {
			System.out.println("Name:"+name);
			System.out.println("Age:"+age);
			System.out.println("Mobile number:"+mobileNum);
			System.out.println("Adhaar Number:"+adharNumber);
			System.out.println("Pan Number:"+panNumber);
			System.out.println("Account Number:"+accountNumber);
			System.out.println("Address:"+adddress);
			
		}else {
			System.err.println("Invalid user");
		}


		
		

	}

}
