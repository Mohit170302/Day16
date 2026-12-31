package com.google;

public class ArrayReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4,6,5,7,8};
		
//		for(int i=a.length-1;i>=0;i--) {
//			System.out.println(a[i]);
//		}
		
		for (int i = 0; i < a.length - 1; i++) {
		    for (int j = 0; j < a.length - 1 - i; j++) {
		        int temp = a[j];
		        a[j] = a[j + 1];
		        a[j + 1] = temp;
		    }
		}
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		

	}

}
