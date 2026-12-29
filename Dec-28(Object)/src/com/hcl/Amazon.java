package com.hcl;

public class Amazon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AmazonUser user1=new AmazonUser("Mohit@123", "Mohit123", "Mobile");
		AmazonUser user2=new AmazonUser("Rohit@123", "Rohit123", "TV");
		AmazonUser user3=new AmazonUser("Rahul@123", "Rahul123", "AC");
		
		System.out.println("name:"+user1.userName+","+user1.passward+","+user1.category);
		System.out.println("name:"+user2.userName+","+user2.passward+","+user2.category);
		System.out.println("name:"+user3.userName+","+user3.passward+","+user3.category);

	}

}
