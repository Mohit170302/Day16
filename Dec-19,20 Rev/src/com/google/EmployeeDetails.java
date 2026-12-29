package com.google;

public class EmployeeDetails {
	String name;
	int age;
	String department;
	static int companyCode=1234;
	
	public void employee1() {
		name="Mohit";
		age=24;
		department="Development";
		
		System.out.println("name:"+name);
		System.out.println("age:"+age);
		System.out.println("Department:"+department);
		System.out.println("Company Code:"+companyCode);
		
	}
	public void employee2() {
		name="Rohit";
		age=27;
		department="Testing";
		
		System.out.println("name:"+name);
		System.out.println("age:"+age);
		System.out.println("Department:"+department);
		System.out.println("Company Code:"+companyCode);
		
	}

}
