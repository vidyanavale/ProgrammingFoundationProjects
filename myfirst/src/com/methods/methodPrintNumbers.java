/*1. write a function named printNumbers that prints first 10 integers.
 * call the function from the main().
 * 
 * 2. write a function named acceptNumber which will accept the integer from user and display 
 * it in function only. call the function from main(). 
 * 
 * */

package com.methods;

import java.util.Scanner;

public class methodPrintNumbers {
	
	public static void printNumbers(int num) {
		
		for(int i= 1;i<=num;i++) {
			
			System.out.println(i);
		}
	}
	public static void acceptNumber(int number) {
			
			System.out.println(number);
		
	}
	
	 public static void main(String args[]) {
			
			Scanner sc =new Scanner(System.in);
			
			System.out.println("Enter the number:");
			int num =sc.nextInt();
			//int number =sc.nextInt();
			//acceptNumber(number);
		printNumbers(num);
			
			//System.out.println("Entered Number is:"+result);
		    sc.close();
		   }

}
