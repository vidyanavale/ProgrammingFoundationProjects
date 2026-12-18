/*Write a function which accept a limit to print Fibonacci series in a function 
 * FibonacciSeries : 0 1 1 2 3 5 8 13 21..(hint:1term 0,2nd term 1 and 3rd =1st+2nd).
 * */package com.methods;

import java.util.Scanner;

public class MethodFibonacciSeries {
	
	static int fibonacciSeries(int num) {
		
		int a=0,b=1,i=1,c;
		
		while(i<=num){
			
			System.out.print(a + " ");	
			c =a+b;
			a=b;
			b=c;		
			i++;		
		}
		return a;
	}
	public static void main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter limit of series:");
		int num =sc.nextInt();
		fibonacciSeries(num);
	    sc.close();
	   }
}
