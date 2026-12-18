
/*Write a function that prints whether the number passed as parameter is divisible by 5 
 * accept the number from user
 */
package com.methods;

import java.util.Scanner;

public class MethodDivisibleby {
	
   public static void checkDivisibleBy(int num) {
	   
	   if(num % 5 ==0) {
		   
		   System.out.println("Number is Divisible by 5");
	   }
	   else {
		   
		   System.out.println("Number is Not Divisible by 5");
	   }
   }
	public static void main(String args[]) {
		
		Scanner sc =new Scanner(System.in);
		System.out.println("Ente the number:");
		int num =sc.nextInt();
		checkDivisibleBy(num);
		
	    sc.close();
	
	}
	
	
 
	

}
