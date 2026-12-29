package com.hcl;

import java.util.Scanner;

public class FoundNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		boolean isFound=false;
		
		int arr[]= {23,43,56,87,99,11,13,41};
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==num) {
				System.out.println("Number found");
				isFound=true;
				break;          //exit from loop
			}
		}
		if(!isFound) {
			System.out.println("Not found");
		}
		sc.close();

	}

}
