package com.hcl;

import com.google.Student;

public class School {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student("Mohit",20, 18);
		

	}
	
	public void details(String name,int rollNum) {
		System.out.println("Name:"+name);
		System.out.println("Roll num:"+rollNum);
		System.out.println("School name:"+Student.schoolName);
		
	}

}
