package com.google;

public class EmployeeDetails {

	String name;
	String id;
	int salary;
	int pf;
	byte experience;

	public EmployeeDetails(String _name, String _id, int _salary, int _pf, byte _experience) {
		this.name = _name;
		this.id = _id;
		this.salary = _salary;
		this.pf = _pf;
		this.experience = _experience;

	}

	public void details() {
		System.out.println("Name:" + name);
		System.out.println("ID:" + id);
		System.out.println("Salary:" + salary);
		System.out.println("Pf:" + pf);
		System.out.println("Experience:" + experience);
		System.out.println("------------------------------------------------");
	}

}
