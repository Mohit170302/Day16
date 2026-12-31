package com.google;

public class VoterId {
	String name;
	int age;
	String address;
	String EpicNum;
	int mobileNumber;

	VoterId(String _name, int _age, String _address, String _EpicNum, int _mobileNumber) {
		this.name = _name;
		this.age = _age;
		this.address = _address;
		this.EpicNum = _EpicNum;
		this.mobileNumber = _mobileNumber;

	}

	public void details() {
		System.out.println("Name:" + name);
		System.out.println("Age:" + age);
		System.out.println("Address:" + address);
		System.out.println("EPIC number:" + EpicNum);
		System.out.println("Mobile Number:" + mobileNumber);
		System.out.println("-------------------------------------");
	}

}
