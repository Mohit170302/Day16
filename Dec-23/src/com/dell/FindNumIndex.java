package com.dell;
 
import java.util.Scanner;
public class FindNumIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num[]= {45,65,87,88,21,33,85,90,56,23,11,99,34,};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number whose index to be find");
		int number=sc.nextInt();
		
		for(int i=0;i<num.length;i++) {
			if(num[i]==number) {
				System.out.println(number+" finds on index number "+i);
			}
		}
		sc.close();
		

	}

}
