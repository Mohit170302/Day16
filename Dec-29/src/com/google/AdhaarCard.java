package com.google;

public class AdhaarCard {
	String name;
	int age;
	String address;
	long adhaarNum;
	int mobileNumber;

	AdhaarCard(String _name, int _age, String _address, long _adhaarNum, int _mobileNumber) {
		this.name = _name;
		this.age = _age;
		this.address = _address;
		this.adhaarNum = _adhaarNum;
		this.mobileNumber = _mobileNumber;

	}

	public void details() {
		System.out.println("Name:" + name);
		System.out.println("Age:" + age);
		System.out.println("Address:" + address);
		System.out.println("Adhaar Number:" + adhaarNum);
		System.out.println("Mobile Number:" + mobileNumber);
		System.out.println("-------------------------------------");
	}

}
