package com.hcl;

public class School {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentDetails student1=new StudentDetails("Mohit", 20, 120,"10th");
		StudentDetails student2=new StudentDetails("Rohit", 19, 121,"9th");
		StudentDetails student3=new StudentDetails("Rahul", 18, 122,"9th");
		StudentDetails student4=new StudentDetails("Vasu", 17, 123,"8th");
		
		student1.details();
		student2.details();
		student3.details();
		student4.details();

	}

}
