package com.hcl;

public class SkipMarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int marks[]= {98,65,12,99,100,45,67,36,86,99,81,82,43,35};
		int totalMarks=100;
		int count=0;
		
		for(int i=0;i<marks.length;i++) {
			if(marks[i]<=totalMarks/2) {
				continue;          //skip whose marks less than 50
			}
			count++;
		}
		System.out.println("Number of student having marks more then 50 is:"+count);
		

	}

}
