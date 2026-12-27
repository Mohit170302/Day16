package com.google.driver;

public class BuyingTwoCars {
public void buy(String name,String model,int ammount,int rto,int gst,int insurence) {
		
		System.out.println("Company:"+name);
		System.out.println("Model:"+model);
		System.out.println("base Price:"+ammount);
		System.out.println("RTO:"+rto);
		int finalPrice=ammount+rto+insurence+(ammount*gst)/100;
		
		System.out.println("Insurence:"+insurence);
		System.out.println("final Price:"+finalPrice);

}
public void buyAnother(String name,String model,int ammount,int rto,int gst,int insurence) {
	
	System.out.println("Company:"+name);
	System.out.println("Model:"+model);
	System.out.println("base Price:"+ammount);
	System.out.println("RTO:"+rto);
	int finalPrice=ammount+rto+insurence+(ammount*gst)/100;
	
	System.out.println("Insurence:"+insurence);
	System.out.println("final Price:"+finalPrice);
}
}
