package com.google;

public class EmployeeSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int basicSalary=45000;
		int houseAllowense=1500;
		short mobileAllowense=200;
	    float increment=5.5f;
	    boolean isPermoted=true;
	    double salary;
	    
	    if(isPermoted==true) {
	    	salary=basicSalary+houseAllowense+mobileAllowense+(basicSalary*increment/100);
	    	System.out.println("Salary after permotion is:"+salary);
	    }else {
	    	System.out.println("No permotion no salary increment");
	    }

	}

}
