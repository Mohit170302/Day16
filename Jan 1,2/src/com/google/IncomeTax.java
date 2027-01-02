package com.google;

import java.util.Scanner;

public class IncomeTax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Entet salary:");
		int salary=sc.nextInt();
		sc.nextLine();
		
		tax(salary);
		sc.close();
		
		

	}
	
	public static void tax(int ammount) {
		int tax=0;
		int finalSalary=0;
		
		if(ammount>400000 && ammount<600000) {
			tax=8;
		}else if(ammount>600000 && ammount<800000) {
			tax=10;
		}else {
			tax=10;
		}
		finalSalary=ammount-(ammount*tax/100);
		System.out.println("Salary after tax deduction:"+finalSalary);
		
	}

}
