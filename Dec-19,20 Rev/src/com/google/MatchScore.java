package com.google;
 //calculate the winner of the cricket match
public class MatchScore {
	public static int india1st=300;
	public static int india2nd=350;
	public static int india3rd=400;
	public static int sl1st=400;
	public static int sl2nd=300;
	public static int sl3rd=200;
	
	public static void Winner() {
		if(((india1st>sl1st) || (india2nd>sl2nd)) &&
				india3rd>sl3rd) {
	         
			System.out.println("India won the series");
		}else {
			System.out.println("Sri lanka won the series");
		}
	}
	

}
