package com.hcl;

public class Bill {

	String name;
	int grocery;
	int clothing;
	String address;

	public Bill(String _name, int _grocery, int _clothing, String _address) {
		this.address = _address;
		this.clothing = _clothing;
		this.grocery = _grocery;
		this.name = _name;
	}

	public void printBill() {                     //print the bill
		int finalBill = grocery + clothing;
		System.out.println("====Bill=====");
		System.out.println("Name:" + name);
		System.out.println("Final bill:" + finalBill);
		System.out.println("Address:" + address);
	}

}
