package com.hcl;

public class Scholarship {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks=Integer.parseInt(args[0]);
		int scholarshipPrice=0;
		
		if(marks>95) {
			scholarshipPrice=100000;
			System.out.println("eligible to get scholarship of RS:"+scholarshipPrice);
		}
		else if(marks>80 && marks<95) {
			scholarshipPrice=80000;
			System.out.println("eligible to get scholarship of RS:"+scholarshipPrice);
		}
		else if(marks>70 && marks<80){
			scholarshipPrice=50000;
			System.out.println("eligible to get scholarship of RS:"+scholarshipPrice);
		}
		else {
			System.out.println("Not eligible to get scholarship");
		}

	}

}
