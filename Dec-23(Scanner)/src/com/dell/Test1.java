package com.dell;
import java.util.Scanner;
public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);//create connection with console
		System.out.println("Enter your name:");

		String name = sc.nextLine();//used to read the string line
	
		System.out.println("Enter age");
		int age=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter height:");
		byte height=sc.nextByte();
		sc.nextLine();
		
		System.out.println("Enter Email:");
		String email = sc.nextLine();
		System.out.println("Name:" + name + ", Email:" + email+", Age:"+age+",height:"+height);
           
		sc.close();
	}

}
