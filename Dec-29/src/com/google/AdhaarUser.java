package com.google;

public class AdhaarUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AdhaarCard user1 = new AdhaarCard("Mohit", 19, "BTM", 290830239, 1234567890);

		AdhaarCard user2 = new AdhaarCard("Rohit", 22, "Jodhpur", 13809238, 1234222290);

		AdhaarCard user3 = new AdhaarCard("Vasu", 28, "Jaipur", 290839328, 987654320);

		user1.details();
		user2.details();
		user3.details();

	}

}
