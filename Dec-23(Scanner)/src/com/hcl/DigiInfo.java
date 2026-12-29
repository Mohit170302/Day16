package com.hcl;

public class DigiInfo {
	
	private static void details() {

		String name = "Mohit Prajapat";
		int accountNumber = 43904293;
		int adhaarNumber = 493024393;
		boolean isKycUpdated = true;
		String panNumber = "FNQP034J";
		System.out.println("=======Details=======");
		System.out.println("NAME:" + name);
		System.out.println("ACCOUNT NUMBER:" + accountNumber);
		System.out.println("ADHAAR NUMBER:" + adhaarNumber);
		System.out.println("IS CUSTOMER KYC UPDATED:" + isKycUpdated);
		System.out.println("PAN CARD NUMBER:" + panNumber);
	}
	public static void verifyAccess() {
		details();
	}

}
