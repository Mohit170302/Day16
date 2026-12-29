package Driver;

import java.util.Scanner;

import com.google.Square;

public class PrintSquare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		sc.hasNextLine();
		Square s=new Square();
		int result=s.square(num);
		System.out.println("Square of "+num+" is:"+result);
		sc.close();

	}

}
