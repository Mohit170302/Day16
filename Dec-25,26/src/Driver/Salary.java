package Driver;

import java.util.Scanner;

import com.google.TaxOnSalary;

public class Salary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter salary:");
		int salary=sc.nextInt();
		
		TaxOnSalary.tax(salary);
		sc.close();

	}

}
