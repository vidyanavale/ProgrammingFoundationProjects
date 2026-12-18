/*
 * write a program to accept the number in function checkprime which find number is prime or not
 * and result is printed in main function.
 * */

package com.methods;

import java.util.Scanner;

public class PrimeNumbers {
	
	static boolean checkPrime(int num) {
		
		if(num<=1) {
			
			return false;
		}
		int i = 2;
		
		while(i<=num / 2) {
			if(num % i == 0) {
				return false;
			}
			i++;
		}
		return true;
	}	
	public static void main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num =sc.nextInt();
		
		if(checkPrime(num)) {
			System.out.println("Prime Number:");
		}else {
			System.out.println("Not Prime Number:");
		}
	    sc.close(); 
	}
}
