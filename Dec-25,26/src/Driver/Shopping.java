package Driver;

import java.util.Scanner;

import com.google.ShoppingDiscount;

public class Shopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int ammount=sc.nextInt();
		ShoppingDiscount.discount(ammount);
		sc.close();

	}

}
