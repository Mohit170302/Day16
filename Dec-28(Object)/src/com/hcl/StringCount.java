package com.hcl;

import java.util.Scanner;

public class StringCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String product[]= {"apple16","samsungS23","LG","Sony","Redmi","apple17","apple18","samsungS24"};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name");
		String name=sc.nextLine();
		int count=0;
		for(int i=0;i<product.length;i++) {
			
			if(product[i].startsWith(name)) {
				continue;                        //skip the current iteration
			}
				count++;
			}
		System.out.println("Total Product except "+name+" is:"+count);
		sc.close();

	}

}
