package com.google;

public class ArraySum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num[];
		num=new int[] {34,65,67,98,99,21,22,45,21,11,78,99,100};
		int sum=0;
		
		for(int i=0;i<num.length;i++) {
			sum+=num[i];
		}
		System.out.println("Total sum of array is:"+sum);

	}

}
