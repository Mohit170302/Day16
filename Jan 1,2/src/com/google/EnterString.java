package com.google;

import java.util.Scanner;

public class EnterString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name[];
		name=new String[5];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name:");
		for(int i=0;i<name.length;i++ ) {
			name[i]=sc.nextLine();
		}
		
		for(int i=0;i<name.length;i++ ) {
			System.out.print(name[i]+" ");
		}
		sc.close();
		

	}

}
