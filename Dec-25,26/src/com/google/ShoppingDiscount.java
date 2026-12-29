package com.google;

public class ShoppingDiscount {

	
		
		public static void discount(int ammount) {
			int disc=0;
			if(ammount>2000 && ammount<4000) {
				disc=5;
			}else if(ammount>4000 && ammount<6000) {
		             disc=10;
		}else {
			disc=20;
		}
			int finalPrice=ammount-ammount*disc/100;
			System.out.println("Final bill after discount:"+finalPrice);

	}

}
