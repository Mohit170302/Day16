package com.hcl;

public class FixedDeposit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int year=Integer.parseInt(args[0]);
		
		if(year>1 && year<3) 
		  {
			System.out.println("you got an intrest of 5%");
		  }
		else if(year>3 && year<5) 
		  {
			System.out.println("you got an intrest of 6.25%");
		  }
		else if(year>5 && year<8) 
		  {
			System.out.println("you got an intrest of 7.25%");
		  }
		else {
		
				System.out.println("you got an intrest of 8%");
			  }
		}
	}


