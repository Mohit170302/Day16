package com.hcl;

public class SubjectSelection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks=Integer.parseInt(args[0]);
		
		if(marks>=95) {
			System.out.println("must take PCB,PCM");
		}
		else if(marks>70 && marks<95) {
			System.out.println("must take commerce");
		}
		else {
			System.out.println("take Arts");
			
		}

	}

}
