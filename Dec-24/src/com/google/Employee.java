package com.google;

import java.util.Scanner;

public class Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter user name:");
		String name = sc.nextLine();
		System.out.println("Enter passward:");
		int passward = sc.nextInt();
		sc.nextLine();

		EmployeeDetails details = new EmployeeDetails();
		details.access(name, passward);

	}

}
