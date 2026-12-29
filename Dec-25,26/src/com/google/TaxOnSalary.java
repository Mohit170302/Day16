package com.google;

public class TaxOnSalary {
	
	public static void tax(int salary) {
		int tax=0;
		if(salary<600000) {
			System.out.println("No tax");
		}else if(salary>600000 && salary<800000) {
			tax=5;
		}else if(salary>800000 && salary<1000000) {
			tax=10;
			
		}else {
			tax=12;
		}
		int finalSalary=salary-salary*tax/100;
		System.out.println("Salary after tax:"+finalSalary);
	}

}
