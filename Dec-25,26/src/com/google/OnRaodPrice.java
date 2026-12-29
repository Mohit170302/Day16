package com.google;

public class OnRaodPrice {

    static int rto;
     static int insurence;
     static int finalPrice;
public static int onRoad(int ammount) {
	if(ammount>400000 && ammount<600000) {
		rto=7;
		insurence=9;
		
	}else if(ammount>600000 && ammount<800000) {
		rto=9;
		insurence=10;
	}else {
		rto=10;
		insurence=12;
	}
	finalPrice=ammount+(ammount*rto/100)+(ammount*insurence/100);
	return finalPrice;
}

}
