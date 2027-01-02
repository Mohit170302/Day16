package com.google;

public class PrintDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrintDetails p=new PrintDetails();
		PrintDetails d=p;    //copy the reference
		
		//d=new PrintDetails();//create new Reference
		System.out.println(d==p);  //T->copy,  F->new Reference
		d.details();

	}
	
	public void details() {
		System.out.println("Name:Mohit");
		System.out.println("Age:24");
		
	}

}
