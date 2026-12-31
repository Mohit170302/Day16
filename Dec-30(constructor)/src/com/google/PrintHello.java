package com.google;

public class PrintHello {
	
	PrintHello(){
		print();        
		
	}
	
	public static void print() {
		System.out.println("Hello");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	    PrintHello p=new PrintHello();	
     
	}

}
/*calling static method from constructor (in same class)
 * 
 * use class name for static method for call in constructor(diff class)
 * 
 * import that package class and then use class name for static method for call in constructor(diff package)
 */
