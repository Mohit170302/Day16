package com.google;

public class Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EmployeeDetails employee1=new EmployeeDetails("Mohit","Mohit123", 100000, 6000,(byte)6);
		
		EmployeeDetails employee2=new EmployeeDetails("Rohit","Rohit143", 900000, 5000,(byte)4);
		
		EmployeeDetails employee3=new EmployeeDetails("Vasu","Vasu223", 800000, 4000,(byte)3);
		
		employee1.details();
		employee2.details();
		employee3.details();

	}

}
