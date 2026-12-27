package com.google;

public class EmployeeDetails {
	String name;
	int id;
	int salary;
	int increment;
	
	public void employee1() {
		name="Mohit";
		id=1234;
		salary=10000;
		increment=10;
		
		System.out.println("Name:"+name);
		System.out.println("ID"+id);
		int finalSalary=salary+(salary*increment)/100;
		System.out.println("Salary:"+finalSalary);
		System.out.println("----------------------------------------------");
	}
	public void employee2() {
		name="Rohan";
		id=4321;
		salary=10000;
		increment=17;
		
		System.out.println("Name:"+name);
		System.out.println("ID"+id);
		int finalSalary=salary+(salary*increment)/100;
		System.out.println("Salary:"+finalSalary);
		System.out.println("----------------------------------------------");
	}
	public void employee3() {
		name="Rahul";
		id=2345;
		salary=10000;
		increment=13;
		
		System.out.println("Name:"+name);
		System.out.println("ID"+id);
		int finalSalary=salary+(salary*increment)/100;
		System.out.println("Salary:"+finalSalary);
		System.out.println("----------------------------------------------");
	}

}
