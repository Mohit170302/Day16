package com.google;
import java.util.Arrays;
public class Sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num[]= {34,76,45,98,99,23,65,87,4,24};
		String name[]= {"mohit","vasu","rahul","vipin","sonu"};
		
		Arrays.sort(num);
		for(int i=0;i<num.length;i++) {
			System.out.println(num[i]);
		}
		
		Arrays.sort(name);
		for(int i=0;i<name.length;i++) {
			System.out.print(name[i]+",");
		}

	}

}
