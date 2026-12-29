package com.dell;

import java.util.Scanner;

public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter name:");
		String name = sc.nextLine();
		
		System.out.println("Enter Roll no.:");
		int rollNumber=sc.nextInt();
		
		System.out.println("Enter age:");
		byte age = sc.nextByte();
		sc.nextLine();
		
		System.out.println("Enter address:");
		String address = sc.nextLine();
		
		System.out.println("Enter marks:");
		byte marks = sc.nextByte();
		sc.close();

		System.out.println("=============Details==============");
		System.out.println("Name:" + name);
		System.out.println("Roll number:"+rollNumber);
		System.out.println("Age:" + age);
		System.out.println("Address:" + address);
		System.out.println("Marks:" + marks);
	}

}
