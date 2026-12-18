/* Accept hte number from user and check if the number is divisible by 5.*/


package com.loops;

import java.util.Scanner;

public class CheckDivisibleBy {
	
	public static void main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num =sc.nextInt();
		if(num % 5==0) {
			System.out.println("number is divisible by 5");
		}
		else {
			System.out.println("number is not divisible by 5");
		}
		
		sc.close();
		
	}

}
