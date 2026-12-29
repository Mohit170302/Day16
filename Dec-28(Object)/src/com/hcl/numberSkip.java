package com.hcl;

public class numberSkip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           for(int i=1;i<=10;i++) {
        	   if(i%3==0) {
        		   continue; //skip the number which is multiple of 3
        	   }
        	   System.out.println(i);
        	   
           }
	}

}
