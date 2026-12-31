package com.google;

public class SbiYono extends Object{ //Object class is parent of all class
	//instance variable/attribute
	long accountNo;
	String pin;
	int otp;
	int ammount;
	
	public SbiYono(long _accountNo,String _pin,int _ammount) {
		this.accountNo=_accountNo;
		this.pin=_pin;
		this.ammount=_ammount;
	}
	
	public SbiYono(int _otp,int _ammount,long _accountNo) {
	this.otp=_otp;
	this.ammount=_ammount;
	this.accountNo=_accountNo;
	}
	
	public void display() {
		System.out.println("Account no.="+accountNo);
		System.out.println("pin:"+pin);
		System.out.println("Ammount:"+ammount);
		
	}
	public void display2() {
		System.out.println("Account no.="+accountNo);
		System.out.println("otp:"+otp);
		System.out.println("Ammount:"+ammount);
		
	}
	
	

}
