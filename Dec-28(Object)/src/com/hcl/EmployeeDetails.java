package com.hcl;

public class EmployeeDetails {
	String name;
	String userName;
	int id;
	static String companyName = "HCl";

	public EmployeeDetails(String _name, String _userName, int _id) { // constructor with parameters
		this.name = _name;
		this.userName = _userName;
		this.id = _id;
	}

	public void details() {
		System.out.println("Name:" + name);
		System.out.println("User name:" + userName);
		System.out.println("Id:" + id);
		System.out.println("Company Name:" + companyName);
	}

}
