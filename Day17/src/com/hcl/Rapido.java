package com.hcl;
//class for charges for rapido ride
public class Rapido {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="mohit";
		String from="BTM";
		String to="xyz";
		int kmRides=Integer.parseInt(args[0]); //taking input from user
		int minCharges=50;
		int minKm=10;
		int rsPerKm=20;
		int finalPrice;

		System.out.println("Name:"+name);
		System.out.println("Source:"+from);
		System.out.println("Destination:"+to);
		
		//checking criteria
		if(kmRides>=minKm) {
			finalPrice=kmRides*rsPerKm;
			System.out.println("total ride for this ride is:"+finalPrice);
		}else {
			finalPrice=minCharges+kmRides*rsPerKm;
			System.out.println("total ride for this ride is:"+finalPrice);
		}
		
 		

	}

}
