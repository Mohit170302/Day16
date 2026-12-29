package com.google;

public class NumberTable {
	
	public static void table(int number) {
		int num=0;
		for(int i=1;i<=10;i++) {
			num=number*i;
			System.out.println(number+" x "+i+" = "+num);
			
		}
		
	}

}
