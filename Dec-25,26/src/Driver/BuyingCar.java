package Driver;

import java.util.Scanner;

import com.google.OnRaodPrice;

public class BuyingCar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter car model:");
		String car=sc.nextLine();
		System.out.println("Enter car Ex-showroom price:");
		int price=sc.nextInt();
		sc.nextLine();
		
		int finalPrice=OnRaodPrice.onRoad(price);
		System.out.println("On road price for car model "+car+" is="+finalPrice);
		sc.close();
		
		
		

	}

}
