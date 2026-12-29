package com.driver;

public class DL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int userAge=Integer.parseInt(args[0]);
		int minAge=18;
		int maxAge=60;
		
		if(userAge>=minAge && userAge<=maxAge) {
			System.out.println("eligible to DL");
		}else {
			System.out.println("not eligible for DL");
		}

	}

}
