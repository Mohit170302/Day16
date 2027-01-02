package com.google;

import java.util.Scanner;

public class NumberGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int chances=0;
		
		while(chances<5) {
			System.out.println("Enter number:");
			int number=sc.nextInt();
			sc.nextLine();
			
			if(number==15) {
				System.out.println("YOU WIN");
				break;
			}else {
				System.out.println("Try again");
				chances++;
			}
		}
		sc.close();

	}

}
