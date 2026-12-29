package com.hcl;

import java.util.Scanner;

public class DigiDataBase {

	static String persons[] = { "Aarav@101", "Aditi@214", "Akash@327", "Ananya@438", "Arjun@549", "Bhavana@651",
			"Chetan@762", "Deepa@873", "Dinesh@984", "Divya@115", "Farhan@226", "Gaurav@337", "Geetha@448",
			"Harish@559", "Isha@661", "Jyoti@772", "Karan@883", "Kavya@994", "Kiran@125", "Lakshmi@236", "Manoj@347",
			"Meera@458", "Mohit@332", "Neha@569", "Nikhil@671", "Pooja@782", "Pradeep@893", "Priya@904", "Rahul@135",
			"Ramesh@246", "Ravi@357", "Rekha@468", "Rohit@579", "Sakshi@681", "Sanjay@792", "Sara@803", "Shreya@914",
			"Sneha@145", "Suresh@256", "Swati@367", "Tanvi@478", "Uday@589", "Varun@691", "Vidya@702", "Vikram@813",
			"Vinay@924", "Yash@155", "Zoya@266", "John@377", "Maria@488" };

	static Scanner sc = new Scanner(System.in);
	static String user;

	public static void userName() {
		System.out.println("Enter user name");
		user = sc.nextLine();
		for (int i = 0; i < persons.length; i++) {
			if (persons[i].equals(user)) {
				System.out.println("User name found");
				DigiLogin.pin();
				return;
			}
		}
		System.err.println("User not found.You need to Sign in first");
	}
}
