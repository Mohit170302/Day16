package com.driver;

public class ExamForm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int userAge=Integer.parseInt(args[0]);
		int minAge=18;
		int maxAge=40;
		if(userAge>=minAge && userAge<=maxAge) {
			System.out.println("you are eligible for fill the form");
		}else {
			System.out.println("you are not eligible for fill the form");
			
		}

	}

}
