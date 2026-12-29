package com.google;

import java.util.Scanner;

public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
	         while(true) {
			System.out.println("Enter user name:");
            String userName=sc.nextLine();
            if(userName.equals("Mohit@123")) {
            	System.out.println("Correct");
            	break;
            }else {
            	System.out.println("Try Again");
            }
		}
	         sc.close();
	}

}
