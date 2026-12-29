package com.google;
 // details about the crime
public class CyberFraud {

	
	String name;
	String crimeDate;
	String crimeDay;
	String address;
	int lostAmmount;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CyberFraud report=new CyberFraud();
		report.details();   //calling method by using object

	}
	private void details() {
		name="Mohit";
		crimeDate="20-12-2026";
		crimeDay="saturday";
		address="JODHPUR";
		lostAmmount=200000;
		System.out.println("Name:"+name);
		System.out.println("Crime Date:"+crimeDate);
		System.out.println("Crime Day:"+crimeDay);
		System.out.println("Address:"+address);
		System.out.println("Lost Ammount:"+lostAmmount);
	}

}
