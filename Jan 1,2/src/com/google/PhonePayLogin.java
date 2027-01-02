package com.google;

public class PhonePayLogin {

	String name;
	int passward;
	char securityChar;

	public PhonePayLogin(String _name, int _passward, char _securityChar) {
		this.name = _name;
		this.passward = _passward;
		this.securityChar = _securityChar;
		operations();

	}

	public void operations() {
		System.out.println("Name:"+name);
		System.out.println("Passward:"+passward);
		System.out.println("Security Charector:"+securityChar);
		
	}

}
