package com.google;

public class SumToIndex {
	
	int arr[]= {12,44,77,83,99,90,32,56,88,45,11,32,45,76};
	
	public void sum(int index) {
		int finalSum=0;
		for(int i=0;i<index;i++) {
			finalSum+=arr[i];
			}
		System.out.println("Sum to the given index:"+finalSum);
		
	}
	

}
