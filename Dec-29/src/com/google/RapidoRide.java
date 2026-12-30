package com.google;

public class RapidoRide {
	String name;
	String source;
	String destination;
	String payMode;
	
	public RapidoRide(String _name,String _source,String _destination,String _payMode) {
		this.name=_name;
		this.source=_source;
		this.destination=_destination;
		this.payMode=_payMode;
		
	}
	
	public void details() {
		if(payMode.equals("CASH")){
			System.out.println("Name:"+name);
			System.out.println("source:"+source);
			System.out.println("destination:"+destination);
			System.out.println("Pay Mode:"+payMode);
			System.out.println("For cod 10rs extra charge");   //10rs extra for cod
		    System.out.println("--------------------------");
		}
		else {
			System.out.println("Name:"+name);
			System.out.println("source:"+source);
			System.out.println("destination:"+destination);
			System.out.println("Pay Mode:"+payMode);
			 System.out.println("--------------------------");
		}
	}

}
