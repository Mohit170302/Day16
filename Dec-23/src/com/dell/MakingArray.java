package com.dell;


//Making Integer array from taking input from user
import java.util.Scanner;
public class MakingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int num[]=new int[5];
		int element=0;
		
		System.out.println("Enter element in array");
		for(int i=0;i<num.length;i++) {
			element=sc.nextInt();
			num[i]=element;
			
		}
		sc.close();
		for(int i=0;i<num.length;i++) {
			System.out.print(num[i]+" ");
		}
		

	}

}
