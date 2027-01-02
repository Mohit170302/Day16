package com.google;

public class Student {
	String name;
	int rollNum;
	int standard;
	static String schoolName="YCL";
	
	Student(String _name,int _rollNum,int _standard){
		this.name=_name;
		this.rollNum=_rollNum;
		this.standard=_standard;
	}
	
	void details() {
		System.out.println("Name:"+name);
		System.out.println("Roll num:"+rollNum);
		System.out.println("Standard:"+standard);
		System.out.println("School name:"+schoolName);
	}

}
