package com.loops;

public class EvenNumberFromRange {
	public static void main(String args[]) {
		//Display Even numbers from 100 to 200 range.
		
		System.out.println("Display Even numbers from 100 to 200 range.");
		int i=100;
		while(i<=200) {
			
			 System.out.println(i);
			 i+=2;
		}
		
		System.out.println("Display Even numbers from 100 to 200 range using FOR Loops.");
		
		for(i=100;i<=200;i+=2) {
			
			 System.out.println(i);
		}
	}

}
