package com.hcl;

public class ClearDought {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    
		String name=args[0];
		String name1="Mohit";
		/**
		 * when we give string in command line argument the string create new object 
		 * == checks the reference point so name==name1 not match
		 */
		if(name==name1) {
			System.out.println("Match");
		}
		/**
		 * .equals checks the content in the reference so name1.equals(name) will match
		 */
		
		if(name.equals(name1)) {
			System.out.println("Match1");
		}
	}

}
