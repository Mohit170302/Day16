package com.google;

public class Finding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] names = { "Aarav", "Rohan", "Arjun", "Vikram", "Karan", "Rahul", "Aditya", "Nikhil", "Siddharth",
				"Varun" };
		boolean isFound = false;
		for (int i = 0; i < names.length; i++) {
			if (names[i].equals("Rahul")) {
				System.out.println("Name found at index=" + i);
				isFound = true;
			}
		}
		if (!isFound) {
			System.out.println("Name not available");
		}

	}

}
