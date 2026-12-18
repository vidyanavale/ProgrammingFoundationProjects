/* Write a program to accept two parameters as integers.The function should add the two integers 
 * and return the result . the result should be printed in main ()
 * */

package com.methods;

import java.util.Scanner;

public class AdditionOfIntegers {

	
	public static int addition(int a,int b) {
		
		return a+b;
				
	}
	
	public static void main(String args[]) {
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the first Number:");
		int a= sc.nextInt();

		System.out.println("Enter the Second Number:");	
		int b =sc.nextInt();	
		
		int result = addition(a,b);
		System.out.println("Addition of Two Integers is:"+result);
		
		sc.close();
	}
}
