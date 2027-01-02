package com.google;

public class EvenSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num[];
		num=new int[] {12,43,56,87,99,88,34,54,22};
		int sum=0;
		for(int i=0;i<num.length;i++) {
			if(num[i]%2==0) {
				sum+=num[i];
			}
		}
		System.out.println("Sum of even number:"+sum);

	}

}
