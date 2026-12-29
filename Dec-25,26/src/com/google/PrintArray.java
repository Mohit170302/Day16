package com.google;

import java.util.Scanner;

public class PrintArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]=new int[10];
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the array");
		for(int i=0;i<arr.length;i++) {
			int input=sc.nextInt();
			arr[i]=input;
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		sc.close();

	}

}
