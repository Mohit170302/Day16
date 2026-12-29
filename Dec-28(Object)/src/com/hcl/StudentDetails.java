package com.hcl;

public class StudentDetails {
	
	String name;
	int age;
	int rollNumber;
	String standard;
	static String schoolName="YCL";
	
	public StudentDetails(String _name,int _age,int _rollNumber,String _standard) {
		this.name=_name;
		this.age=_age;
		this.rollNumber=_rollNumber;
		this.standard=_standard;
		
	}
	
	public void details() {
		System.out.println("name:"+name);
		System.out.println("Roll Number:"+rollNumber);
		System.out.println("Standard:"+standard);
		System.out.println("School Name:"+schoolName);
	}

}
