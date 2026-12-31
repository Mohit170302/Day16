package com.hcl;

import com.google.Car;

public class CarDetails {
	public String name;
	String model;
	int manuYear;
	int price;
	
	public CarDetails(String _name,String _model,int _manuYear,int _price) {
		this.name=_name;
		this.model=_model;
		this.manuYear=_manuYear;
		this.price=_price;
		
		Car r=new Car();
		r.details(name,model,price);   //calling instance method of other package by creating object in constructor 
		
	}

}
