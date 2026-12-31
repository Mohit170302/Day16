package com.hcl;

import com.google.Employee;

public class EmployeeDetail {
	public static String name;
	public static String id;
	public static int experince;
	
	public EmployeeDetail(String _name,String _id,int _experince){
		this.experince=_experince;
		this.id=_id;
		this.name=_name;
		Employee.print();   //calling static method in constructor from other package by using class name
	}

	
	
	
}
