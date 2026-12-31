package com.google;

public class MostExpensive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String bookTitles[];
		int prices[];
		
		bookTitles = new String[] { "Java Basics", "Data Structures", "Operating Systems", "Computer Networks",
				"Database Systems", "Software Engineering" };

		prices = new int[] { 350, 499, 420, 380, 590, 399 };
		
		int expensive=0;
		
		for(int i=0;i<prices.length;i++) {
			if(prices[i]>prices[expensive]) {
				expensive=i;
			}
			
		}
		System.out.println("Most expensive book:"+bookTitles[expensive]+" with price:"+prices[expensive]);

	}

}
