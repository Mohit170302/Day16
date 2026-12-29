package Driver;

import java.util.Scanner;

import com.google.Cube;

public class PrintCube {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		sc.hasNextLine();
		Cube c = new Cube();
		int result = c.cube(num);
		System.out.println("Cube of " + num + " is:" + result);
		sc.close();

	}
}
