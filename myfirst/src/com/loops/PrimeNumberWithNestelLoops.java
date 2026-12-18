//Print prime numbers between 10 to 50;

package com.loops;

public class PrimeNumberWithNestelLoops {

	public static void main(String args[]) {
		
		System.out.println("print ");
		
		for(int num=10;num<=50;num++) {
			
			boolean isPrime =true;
			
			for(int i=2; i<num;i++)
			{
				
				if(num % i ==0) {
					isPrime =false;
					break;			
				}
			}	
			if(isPrime) {
			System.out.println(num);
			}
		}
	
	}
}
