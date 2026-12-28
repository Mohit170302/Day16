package com.dell;

import com.hcl.AccessDetails;

public class Digilocker {

	public static void main(String[] args ) {
	    int pin=Integer.parseInt(args[0]);
		// TODO Auto-generated method stub
    AccessDetails d=new AccessDetails();
    d.access('U', pin);
		
	}
	


}
