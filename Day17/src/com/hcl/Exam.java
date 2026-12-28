package com.hcl;

public class Exam {
	static boolean isSelected;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	float minHeight=5.9f;
	int minMarks=97;
	int userMarks=Integer.parseInt(args[0]);
	float userHeight=Float.parseFloat(args[1]);
	
	System.out.println(isSelected=userMarks>=minMarks && userHeight>=minHeight);
	
	

	}

}
