package com.google.driver;

public class FixedDeposit {
	int ammount ;
	int forDays;
	float intrest;
	
	public void person1() {
		ammount=100000;
		forDays=444;
		intrest=6.25f;
		double finalAmmount=ammount+(ammount*intrest)/100;
		
		System.out.println("intrest for "+ammount+" after "+forDays+" at intrest rate of "+intrest+" is "+finalAmmount);
	}
	public void person2() {
		ammount=100000;
		forDays=600;
		intrest=6.50f;
		double finalAmmount=ammount+(ammount*intrest)/100;
		
		System.out.println("intrest for "+ammount+" after "+forDays+" at intrest rate of "+intrest+" is "+finalAmmount);
	}
	public void person3() {
		ammount=100000;
		forDays=888;
		intrest=7.25f;
		double finalAmmount=ammount+(ammount*intrest)/100;
		
		System.out.println("intrest for "+ammount+" after "+forDays+" at intrest rate of "+intrest+" is "+finalAmmount);
	}

}
