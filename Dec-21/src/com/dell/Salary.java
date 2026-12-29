package com.dell;

import com.hcl.TaxOnSalary;

public class Salary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long sal=Long.parseLong(args[0]);
		TaxOnSalary t=new TaxOnSalary();
		
		long NetSalary=t.tax(sal);
		System.out.println("Final salary after tax deduction:"+NetSalary);
				

	}

}
