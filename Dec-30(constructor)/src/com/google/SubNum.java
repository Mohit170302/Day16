package com.google;
	public class SubNum {
		 int num1;
		 int num2;
		
		 public SubNum(int _num1,int _num2) {
			// TODO Auto-generated constructor stub
		this.num1=_num1;
		this.num2=_num2;
		    
		sub();               //we can call method from constructor in same class
		}
		
        public void sub() {
        	System.out.println("num1-num2="+(num1-num2));
        }
        
        public static void main(String[] args) {
			// TODO Auto-generated method stub
        	SubNum s=new SubNum(20,10);

		}

}
//call instance method from constructor(same class)
// we can call instance method of other class from constructor by creating their class object in constructor(different class)
// we can call instance method of other class from constructor by creating their class object in constructor and import their package(in diff package)