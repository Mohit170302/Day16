package com.google;

import java.util.Scanner;

public class FindingName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name to find:");
		String find=sc.nextLine();
		
		String name[];//array deceleration
		
		//array initialization
		name=new String[5];
		//assign values
		name[0]="Mohit";
		name[1]="Rahul";
		name[2]="vasu";
		name[3]="Akash";
		name[4]="yogi";
		boolean isFound=false;
		
		for(int i=0;i<name.length;i++) {
			if(name[i].equals(find)) {
				System.out.println("Name found on index:"+i);
				isFound=true;
			}
		}
		if(!isFound) {
			System.out.println("Name not found");
			
		}

	}

}
