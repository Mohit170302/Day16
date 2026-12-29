package com.google;

public class PersonalDetails {
	String name;
	int age;
	long mobileNumber;
	
	private void detail() {
		name="Mohit";
		age=27;
		mobileNumber=983138489;
		
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Mobile Number:"+mobileNumber);
		
		
	}
	public void accesDetail(int otp) {
		int pin=30949;
		if(otp==pin) {
			System.out.println("You can excess the details");
			detail();
			
		}else {
			System.out.println("Your otp dont match");
		}
		
	}

}
