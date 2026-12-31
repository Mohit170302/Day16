package com.google;

import com.google.driver.SecurityPin;

public class SecurityChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SecurityPin p=new SecurityPin();
		p.security(334466);

	}
	public boolean pin(char a) {
		if(a=='H') {
			return true;
		}else {
			return false;
		}
		
		
	}

}
