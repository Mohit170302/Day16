package com.hcl;
//checking eligibility for taking loan
public class TakingLoan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int userCreditScr=Integer.parseInt(args[0]); //taking command line argument from user
		int userAge=Integer.parseInt(args[1]);
		int minCreditScr=690;
        int minUserAge=20;
        int maxUserAge=60;
        
        if(userAge>=minUserAge && userAge<=maxUserAge) {       //check the condition
        if(userCreditScr>=minCreditScr) {
        	System.out.println("You are eligable for loan");
        }else {
        	System.out.println("You are not eligable for loan");
        }
        }else {
        	System.out.println("You are not eligable for loan");
        	
        }

	}

}
