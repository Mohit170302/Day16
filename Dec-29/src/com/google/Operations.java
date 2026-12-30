package com.google;

public class Operations {
	String name;
	String work;
	String accountType;
	int ammount;
	int bankBalance;
	int year;
	int loanAmmount;
	int fdAmmount;

	public Operations(String _name,String _accountType, String _work, int _ammount, int _bankBalance) {
		// TODO Auto-generated constructor stub
		this.accountType=_accountType;
		this.name = _name;
		this.work = _work;
		this.ammount = _ammount;
		this.bankBalance = _bankBalance;
	}

	public Operations(String _name,String _work, int _loanammount) {
		// TODO Auto-generated constructor stub
		this.name = _name;
		this.work = _work;
		this.loanAmmount = _loanammount;
	}

	public Operations( String _name,String _work, int _fdammount, int _year) {
		// TODO Auto-generated constructor stub
		this.name = _name;
		this.work = _work;
		this.fdAmmount = _fdammount;
		this.year = _year;
	}

	public void operations() {
		System.out.println("Name:" + name);

		if (work.equals("Debit")) {
			Transaction.debit(ammount, bankBalance);
		} else if (work.equals("Credit")) {
			Transaction.credit(ammount, bankBalance);
		} else if (work.equals("Loan")) {
			Loan.loan(loanAmmount);
		} else if (work.equals("FD")) {
			FixedDeposit.fd(fdAmmount, year);
		} else {
			System.err.println("Invalid ");
		}

	}

}
