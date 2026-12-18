/*
 * write a function Factorial which accept the number from user and print  the
 * Factorial of number in main();
 * 
 * */package com.methods;
 
import java.util.Scanner;

	public class MethodFactorial {
			
		static int CalculateFacorial(int num){
			
			int fact=1;
			int i=1;

			while(i <= num) {
				fact=fact*i;
				i++;
			}
			System.out.println(fact);
			return fact;
		}
		
	   public static void main(String args[]) {
			
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num =sc.nextInt();
		
		int result =CalculateFacorial(num);
		
		System.out.println("Factorial of Number is:"+result);
	    sc.close();
   }
}
