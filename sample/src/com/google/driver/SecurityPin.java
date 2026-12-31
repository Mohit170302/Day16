package com.google.driver;

import com.google.SecurityChar;

public class SecurityPin {
	
	public void security(int otp) {
		SecurityChar c=new SecurityChar();
		boolean b= c.pin('H');
		
		if(b==true) {
			if(otp==334466) {
				System.out.println("your security charector and pin are correct,you have acces to log in");
			}else {
				System.out.println("your security charector correct but pin is incorrect,you dont have acces to log in");
			}
		}else {
			System.out.println("your security charector and pin are not correct,you have to try again");
		}
	}

}
