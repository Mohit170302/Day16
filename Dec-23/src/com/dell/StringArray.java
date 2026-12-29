package com.dell;
//create a string array by taking input from user
import java.util.Scanner;

public class StringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s[] = new String[5];
		Scanner sc = new Scanner(System.in);//connects with console
		String input;
		System.out.println("Enter Strings:");
		for (int i = 0; i < s.length; i++) {
			input = sc.nextLine();
			s[i] = input;
		}
		sc.close();

		for (int i = 0; i < s.length; i++) {
			System.out.print(s[i]+" ");
		}
	}

}
