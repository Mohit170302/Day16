package com.dell;

public class ApplyDl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int userAge=Integer.parseInt(args[0]);
		int  maxAge=60;
		int minAge=18;
		boolean result=(userAge>minAge)&&(userAge<maxAge); //1 condition is false result is false
		System.out.println(result);
		boolean result2=(userAge>minAge)||(userAge<maxAge);//1 condition is true result is true
		System.out.println(result2);

	}

}
