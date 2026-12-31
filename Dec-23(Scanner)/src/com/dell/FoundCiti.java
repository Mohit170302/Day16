package com.dell;

import java.util.Scanner;

public class FoundCiti {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] cities = { "Bengaluru", "Mumbai", "Delhi", "Chennai", "Kolkata", "Hyderabad", "Pune", "Ahmedabad",
				"Jaipur", "Lucknow", "Surat", "Kanpur", "Nagpur", "Indore", "Bhopal", "Patna", "Vadodara", "Coimbatore",
				"Kochi", "Mysuru" };

		Scanner sc = new Scanner(System.in);
		String citi;
		boolean isFound = false;
		System.out.println("Enter citi name:");
		citi = sc.nextLine();
		for (int i = 0; i < cities.length; i++) {
			if (cities[i].equals(citi)) {
				System.out.println("Citi Found on index:" + i);
				isFound = true;
				break;

			}
		}
		sc.close();
		if (!isFound) {
			System.out.println("Not Found");
		}

	}

}
