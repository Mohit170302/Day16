package com.dell;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ammount=1000;
		if(ammount<0)
			System.out.println("hii");//this line not execute bcz in if condition is false
		System.out.println("hello");
		
		if(ammount>0) {
			System.out.println("hii 1"); //this line execute bcz in if condition is true
			System.out.println("hello 1");
		}

	}

}
