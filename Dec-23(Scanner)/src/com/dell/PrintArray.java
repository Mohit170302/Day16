package com.dell;

//print the array till user given length
import java.util.Scanner;

public class PrintArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num[] = { 45, 65, 87, 88, 21, 33, 85, 90, 88, 56, 23, 11, 99, 34, 88 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length of an array:");
		int length = sc.nextInt();

		for (int i = 0; i < length; i++) {
			System.out.print(num[i]+" ");
		}
		sc.close();

	}

}
