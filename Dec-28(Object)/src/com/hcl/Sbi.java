package com.hcl;

public class Sbi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SbiUser user1=new SbiUser("Mohit","Prajapat","Mohit@123", 1234);
		
		SbiUser user2=new SbiUser("Rahul","kunar","Rahul@123", 5678);
		
		System.out.println(user1.firstName+","+user1.lastName+","+user1.userName+","+user1.passward+","+user1.intrest);
		
		System.out.println(user2.firstName+","+user2.lastName+","+user2.userName+","+user2.passward+","+user2.intrest);
		

	}

}
