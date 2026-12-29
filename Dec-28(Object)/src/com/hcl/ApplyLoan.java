package com.hcl;

public class ApplyLoan {
	String name;
	String accountType;
	int loanAmmount;
	int loanForYears;
	static int intrest=7;
	
	public ApplyLoan(String _name,String _accountType,int _loanAmmount,int _loanForYears) {
		this.name=_name;
		this.accountType=_accountType;
		this.loanAmmount=_loanAmmount;
		this.loanForYears=_loanForYears;
		
	}
	public void loan() {
		int fullRepaidAmmount=loanAmmount+(loanAmmount*intrest/100)*loanForYears;
		System.out.println("Name:"+name);
		System.out.println("Account type:"+accountType);
		System.out.println("Loan Ammount:"+loanAmmount);
		System.out.println("Loan for years:"+loanForYears);
		System.out.println("Total ammount repaid after "+loanForYears+" is:"+fullRepaidAmmount);
		System.out.println("-----------------------------------");
	}
	
	

}
