package com.google;

public class BookPrices {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String bookTitles[];
		int prices[];
		
		bookTitles = new String[] { "Java Basics", "Data Structures", "Operating Systems", "Computer Networks",
				"Database Systems", "Software Engineering" };

		prices = new int[] { 350, 499, 420, 380, 450, 399 };
		
		for(int i=0;i<bookTitles.length;i++) {
			System.out.println("Book title:"+bookTitles[i]+" and its price:"+prices[i]);
		}

	}

}
