package com.loops;

public class SumofNaturalNumbers {

	public static void main(String args[]) {
		
		// print sum of first 10 natural numbers.
		int sum=0,i=1;
		while(i<=10) {
			sum= sum+i;
			//System.out.println(sum);
			i++;
			
		}
		System.out.println("Sum of First 10 natural numbers is:"+sum);
		
		// print sum of first 10 natural numbers using for loop.
		int Forsum=0;
		for(i=1;i<=10;i++) {
			
			Forsum= Forsum+i;
			
		}
		System.out.println("Sum of First 10 natural Numbers using FOR Loop is:"+sum);
	}
}
