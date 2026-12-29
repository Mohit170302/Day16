package com.dell;

public class CountNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num[]= {45,65,87,88,21,33,85,90,88,56,23,11,99,34,88};
		
		int count =0;
		
		for(int i=0;i<num.length;i++) {
			if(num[i]==88) {
				count++;
			}
			
		}
		System.out.println("The number 88 occures "+count+" times");

	}

}
