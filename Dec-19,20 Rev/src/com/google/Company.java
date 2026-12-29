package com.google;
   // shows the details about company employee
public class Company {
      

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeDetails details=new EmployeeDetails(); //create object of other class to acces the method of that class
		details.employee1();
		details.employee2();
		System.out.println(EmployeeDetails.companyCode); //access the static variable by using class name

	}

}
