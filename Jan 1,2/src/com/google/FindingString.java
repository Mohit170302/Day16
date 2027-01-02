package com.google;

public class FindingString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] names = { "Aarav", "Rohan", "Arjun", "Vikram", "Karan", "Rahul", "Aditya", "Nikhil", "Siddharth",
				"Varun" };
		int count=0;
		for(int i=0;i<names.length;i++) {
			if(names[i].startsWith("A")) {
				count++;
			}
		}
		System.out.println("Name start with A="+count);

	}

}
