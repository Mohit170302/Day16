package Driver;

import java.util.Scanner;

public class FindNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = { 23, 54, 23, 11, 66, 98, 65, 34, 87, 76, 54, 23, 45, 76, 346, 34, 34, 88 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		for (int i = 0; i < arr.length; i++) {
			if (arr[i]==(num)) {
				System.out.println("the number found on index:" + i);
			
			}
		}
		sc.close();

	}

}
