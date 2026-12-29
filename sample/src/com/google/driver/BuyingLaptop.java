package com.google.driver;

public class BuyingLaptop {
	
	static String companyName="ASUS";
	static String model="VivoBook";
	static int ramInGb=16;
	static int ssd=512;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Name:"+companyName);
		System.out.println("Model:"+model);
		System.out.println("Ram:"+ramInGb);
		System.out.println("SSD:"+ssd);
		
		shop1();

	}
	public static void shop1() {
		System.out.println("shop1 i don't have that spec laptop but i give u address of other shop try there");
		shop2();
	}
	public static void shop2() {
		System.out.println("shop2 i don't have that spec laptop but i give u address of other shop try there");
		shop3();
	}
	public static void shop3() {
		System.out.println("shop3 i have that spec laptop");
		
	}
	

}
