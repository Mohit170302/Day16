package Driver;

import java.util.Scanner;

import com.google.SumToIndex;

public class ArraySum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter index:");
		int index=sc.nextInt();
		SumToIndex s=new SumToIndex();
		s.sum(index);
		sc.close();

	}

}
