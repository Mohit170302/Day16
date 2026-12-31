package com.google;

public class SecondHandCar {
	String carName;
	String model;
	String varient;
	int manuYear;
	int running;
	int owner;
	
	 SecondHandCar(String _carName,String _model,String _varient,int _manuYear,int _running,int _owner){
		this.carName=_carName;
		this.model=_model;
		this.varient=_varient;
		this.manuYear=_manuYear;
		this.running=_running;
		this.owner=_owner;
		
	}
	public void details() {
		System.out.println("Car name:"+carName);
		System.out.println("Model:"+model);
		System.out.println("Varient:"+varient);
		System.out.println("Namufacturing year:"+manuYear);
		System.out.println("Running:"+running);
		System.out.println("Owner:"+owner);
		System.out.println("----------------------------------------");
	}
}
