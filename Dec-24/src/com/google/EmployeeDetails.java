package com.google;

public class EmployeeDetails {
	private static void details() {

		String name = "Mohit";
		String idNumber = "Mohit@3322";
		int salary = 100000;
		String policyNumber = "as1212";
		String companyGmail = "Mohit@123";
		System.out.println("Name:" + name);
		System.out.println("ID Nubmber:" + idNumber);
		System.out.println("Salary:" + salary);
		System.out.println("Policy number:" + policyNumber);
		System.out.println("Company's Gmail:" + companyGmail);

	}

	public void access(String userName, int passward) {
		if (userName.equals("Mohit@1122") && passward == 101010) {
			System.out.println("Login succesfull");
			details();

		} else {
			System.err.println("Incorrect log in details");
		}
	}

}
