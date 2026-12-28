package com.hcl;
//check that user account is eligible for motization 
public class YoutubeMonitise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long userSubs=Integer.parseInt(args[0]);
		long userViews=Integer.parseInt(args[1]);
		
		double minView=400000;
		double minSubs=100000;
		
		if(userSubs>=minSubs || userViews>=minView) {
			System.out.println("Your account is eleigible for monitisation");
		}else {
			System.out.println("Your account is not eleigible for monitisation");
		}
		

	}

}
