package com.hcl;
   //calculate the discount price if u have coupon u get extra discount
public class CouponDiscount {
	      int finalPrice=0;
	public  int discount(boolean isCouponAvail,int couponDisc,int ammount) {
		 //coupon is available then other extra discount
		if(isCouponAvail==true) 
		    {
			   if(ammount>=5000 && ammount<=10000) 
			     {
		
			      finalPrice=ammount-couponDisc-(ammount*10/100);
		           }
			          else if(ammount>10000 && ammount<=15000) 
			            {
				
				         finalPrice=ammount-couponDisc-(ammount*20/100);
			               }
			          else
			             {
				           finalPrice=ammount-couponDisc-(ammount*25/100);
			             } 
			 //coupon is not available then other extra discount
			}else
			    {
				if(ammount>=5000 && ammount<=10000) 
				   {
					
					finalPrice=ammount-(ammount*10/100);
				    }
					  else if(ammount>10000 && ammount<=15000) 
					     {
						
						finalPrice=ammount-(ammount*20/100);
					     }
					        else
					          {
						        finalPrice=ammount-couponDisc-(ammount*25/100);
					           } 
				
			
		}
		return finalPrice;
		
	}

}
