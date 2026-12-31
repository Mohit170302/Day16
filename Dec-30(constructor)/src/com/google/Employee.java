package com.google;

import com.hcl.EmployeeDetail;

public class Employee {
	
	public static void main(String[] args) {
		EmployeeDetail e=new EmployeeDetail("Mohit","Mohit@123",12); 
		
	}
	public static void print() {
		System.out.println("name:"+EmployeeDetail.name);
		System.out.println("ID:"+EmployeeDetail.id);
		System.out.println("Experince:"+EmployeeDetail.experince);
	}

}
