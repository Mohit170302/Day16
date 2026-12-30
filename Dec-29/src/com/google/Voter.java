package com.google;

public class Voter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		VoterId user1 = new VoterId("Mohit", 19, "BTM", "SN12334455", 1234567890);

		VoterId user2 = new VoterId("Rohit", 22, "Jodhpur", "SN12134434", 1234222290);

		VoterId user3 = new VoterId("Vasu", 28, "Jaipur", "SN137389219", 987654320);

		user1.details();
		user2.details();
		user3.details();

	}

}
