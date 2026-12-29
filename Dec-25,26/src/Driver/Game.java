package Driver;

import java.util.Scanner;

public class Game {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int count = 0;
		int i = 0;
		while (i < 100) {
			System.out.println("Enter the number:");
			int num = sc.nextInt();
			count++;
			if (num > 0 && num <= 6) {
				if (i == 0) { // game not start
					if (num == 6) {
						i = 1; // game started
					} else {
						System.out.println("Try Again");
					}
				} else if (i + num <= 100) { // already started
					i += num;
				}
			} else {
				System.err.println("Enter number between 1 to 6"); // shows error when we enter number above 6 and below
																	// 1
			}

			System.out.println("Position: " + i); // shows the position where we r
		}

		System.out.println("Total steps to reach 100 is:" + count);
	}
}