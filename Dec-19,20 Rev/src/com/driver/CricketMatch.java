package com.driver;

import com.google.MatchScore;


/**
 * to access static variable and method of other package class we need to import 
 * the package and make the variable and method public so we can access by using 
 * class name
 */
public class CricketMatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("India 1st inning score="+MatchScore.india1st);
		System.out.println("SriLanka 1st inning score ="+MatchScore.sl1st);
		System.out.println("India 2nd inning score="+MatchScore.india2nd);
		System.out.println("SriLanka 2nd inning score ="+MatchScore.sl2nd);
		System.out.println("India 3rd inning score="+MatchScore.india3rd);
		System.out.println("SriLanka 3rd inning score ="+MatchScore.sl3rd);
		
		MatchScore.Winner(); //call the method by using class name

	}

}
