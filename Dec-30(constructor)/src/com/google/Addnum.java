package com.google;

public class Addnum {
	 int num1;
	 int num2;
	
	 public Addnum(int _num1,int _num2) {
		// TODO Auto-generated constructor stub
	this.num1=_num1;
	this.num2=_num2;
	Add a=new Add();     //default constructor call ->of Add class
	a.add(num1,num2);       //we can call method from constructor.Add() method is in different class but in same package
	}


}
