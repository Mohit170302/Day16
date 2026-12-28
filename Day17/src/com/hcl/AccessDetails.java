package com.hcl;

public class AccessDetails {
	
public void access(char c,int pin) {
		
		if(c=='U'&& pin==2314) {
			details();
		}else {
			System.out.println("your security charector and pin does not match.Try Again");
		}
	}
	
	public void details() {
		String name="Mohit";
		int age=22;
		String address="BTM";
		int bankAcc=3894718;
		long adharNum=874187438;
		
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Address:"+address);
		System.out.println("Bank Account number:"+bankAcc);
		System.out.println("Adhar number:"+adharNum);
		
	}

}
