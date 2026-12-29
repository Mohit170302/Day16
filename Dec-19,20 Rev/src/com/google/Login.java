package com.google;
//accrss the details by comparing the condition
public class Login {

	public static void access(int pin,char c) {
		if(pin==12321 && c=='A') {
			System.out.println("You can access your details");
			details();    //direct method calling because it is static method JVM add class name for us 
		}else {
			System.out.println("Cant access ");
		}
		
	}
	private static void details() {
		String name="Mohit Prajapat";
		int  accountNumber=38478374;
		int bankBalance=50000;
		long adharNumber=498580505;
		System.out.println("Name="+name);
		System.out.println("Account Number="+accountNumber);
		System.out.println("Bank Balance="+bankBalance);
		System.out.println("Adhar Number="+adharNumber);
		
	}
}
