package com.google;

public class Interconnect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		tx1();
		tx2();
		tx4();
		

	}
	public static void tx1() {
	  System.out.println("Name:Mohit");
	  System.out.println("transaction 1 on monday");
	  System.out.println("----------------------------------------------");
	}
	public static void tx2() {
		tx3();
		  System.out.println("Name:Mohit");
		  System.out.println("transaction 3 on wednesday");
		  System.out.println("----------------------------------------------");
		}
	public static void tx3() {
		  System.out.println("Name:Mohit");
		  System.out.println("transaction 2 on tuesday");
		  System.out.println("----------------------------------------------");
		}
	public static void tx4() {
		tx6();
		  System.out.println("Name:Mohit");
		  System.out.println("transaction 6 on saturday");
		  System.out.println("----------------------------------------------");
		}
	public static void tx5() {
		  System.out.println("Name:Mohit");
		  System.out.println("transaction 5 on friday");
		  System.out.println("----------------------------------------------");
	}
		  public static void tx6() {
			  
			  System.out.println("Name:Mohit");
			  System.out.println("transaction 4 on thursday");
			  System.out.println("----------------------------------------------");
			  tx5();
			}
		}


