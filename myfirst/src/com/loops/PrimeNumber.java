//Accept the number from user and check whether it is prime number or not

package com.loops;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String args[]) {
		
		int num,isPrime=1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		num=sc.nextInt();
		
		for(int i=2;i<num;i++) {
			if(num%2==0) {
				isPrime =0;
				break;
				
			}
		}
		if(isPrime ==1) {
			System.out.println("it  the prime number:");
		}
		else {
			System.out.println("not the prime number:");
	
		}
		sc.close();
	}
}
