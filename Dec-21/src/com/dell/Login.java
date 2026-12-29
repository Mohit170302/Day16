package com.dell;

import com.hcl.Verification;

public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String username=args[0];
		int pin=Integer.parseInt(args[1]);
		 
		// calling static method by using its class
		Verification.verify(pin, 'P', username);
		

	}

}
