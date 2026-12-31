package com.google;

public class Details {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Details d=new Details();
		Details a=d;   //copy refrence of a in d
		a.detail();
		System.out.println(d==a);

	}
	
	public void detail() {
		System.out.println("Mohit");
	}

}
