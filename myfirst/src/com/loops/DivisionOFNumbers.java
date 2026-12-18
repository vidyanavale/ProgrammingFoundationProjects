/* Accept the numerator and denominator from the user .perform division 
 * and print the result only if DEnominator is not zero.
 * Else print a message that "Denominator can not be zero"*/

package com.loops;

import java.util.Scanner;

public class DivisionOFNumbers {
	
	public static void main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Numerator:");
		int numerator =sc.nextInt();
		
		System.out.println("Enter the Denominator:");
		int denominator =sc.nextInt();
		
		if(denominator !=0) {
			int result = numerator/denominator;
			System.out.println("Division:"+result);
		}
		else {
			System.out.println("Denominator can not be Zero ");
		}
		
		sc.close();
		
	}
}
