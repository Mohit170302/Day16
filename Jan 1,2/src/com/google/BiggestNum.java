package com.google;

public class BiggestNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num[];
		num=new int[] {34,65,67,98,99,21,22,45};
		int maxNum=0;
		
		for(int i=1;i<num.length;i++) {
			if(num[i]>maxNum) {
				maxNum=num[i];
			}
		}
		System.out.println("Biggest number in array:"+maxNum);

	}

}
