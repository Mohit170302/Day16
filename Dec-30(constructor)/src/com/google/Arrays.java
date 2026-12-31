package com.google;

public class Arrays {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3};
		int[] b = a;

		b[0] = 99;

		System.out.println(a[0]);    // 99
		System.out.println(a == b);  // true
		
		int[] c = {4, 5, 6};
		int[] d = c;     //copy refrence of c in d

		d = new int[]{99, 5, 6};  //now d having new refrence

		System.out.println(c[0]);    // 4
		System.out.println(c == d);  // false

	}

}
