package com.dell;

import java.util.Scanner;
//checking the inventory for user to search class
public class CarSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String shopInventry[] = { "Swift", "Baleno", "Creta", "Venue", "Nexon", "Punch", "Harrier", "Thar", "Scorpio",
				"XUV700", "City", "Amaze", "Innova", "Fortuner", "Seltos", "Sonet", "Kiger", "Virtus", "Slavia",
				"Hector" };

		Scanner sc = new Scanner(System.in);
		String carNeed;
		System.out.println("Enter the name:");
		carNeed = sc.nextLine();
		boolean isFound = false;
		for (int i = 0; i < shopInventry.length; i++) {
			if (carNeed.equals(shopInventry[i])) {
				isFound = true;
				System.out.println("Car available in stock");
			}
		}
		sc.close();
		if (!isFound) {
			System.out.println("car is out of stock");
		}

	}

}
