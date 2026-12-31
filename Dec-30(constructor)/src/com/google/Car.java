package com.google;

import com.hcl.CarDetails;

public class Car {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CarDetails c=new CarDetails("Tata","Harrier",2026,1000000);

	}
	public void details(String name,String id,int experince) {
		System.out.println("Name:"+name);
		System.out.println("id:"+id);
		System.out.println("Exp:"+experince);
		
	}

}
