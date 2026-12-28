package com.hcl;
 //check the eligibility for taking loan
public class LoanForCar {
	int minCreditScr=750;
    int minUserAge=20;
    int maxUserAge=60;
    
    CarTotalAmmount car=new CarTotalAmmount(); //create object of another to acces its method
    
     public void eligibility(int age,int creditScore,int ammount) {   //check the condition for loan
    if(age>=minUserAge && age<=maxUserAge && creditScore>=minCreditScr) {
    	System.out.println("you are eligible to taking loan for car");
    	car.rto(ammount);
    }else {
    	System.out.println("you are not eligible to taking loan for car");
    }
    	
    }

}
