package com.driver;
// class to acces the details of customer
import com.google.Login;

public class Banklogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int pin=Integer.parseInt(args[0]);
		Login.access(pin, 'A');       //call the method by using class name

	}

}
