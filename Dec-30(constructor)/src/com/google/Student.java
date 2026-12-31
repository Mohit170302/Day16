package com.google;

import com.hcl.School;

public class Student {
	public String name;
	int rollNum;
	int age;
	public static String schoolName="Kodewala";
	
	public Student(String _name,int _rollNum,int _age) {
		this.name=_name;
		this.rollNum=_rollNum;
		this.age=_age;
		School l=new School();
		l.details(_name, _rollNum);
		
	}

}
