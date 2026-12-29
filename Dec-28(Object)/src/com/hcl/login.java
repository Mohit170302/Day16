package com.hcl;

public class login {
	String name;
	String passward;
	boolean isFingerPrint;
	
	public login(String _name,String _passward,boolean _isFingerPrint) {
		this.name=_name;
		this.passward=_passward;
		this.isFingerPrint=_isFingerPrint;
	}
	
	public void access() {
		if(name.equals("Mohit")&& passward.equals("Mohit@123") && isFingerPrint==true) {
			System.out.println("Login sucessfully");
		}else {
			System.out.println("Invalid details");
		}
	}

}
