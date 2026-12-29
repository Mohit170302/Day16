package com.google;

public class School {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudentDetails s=new StudentDetails();  //create object of other class
		s.student1();
		s.student2();                       // access method of other class by creating of object of that class
		System.out.println(StudentDetails.schoolName); //access the static variable by class name

	}

}
