//write a function check which give result to main function whether the number is even or odd

package com.methods;

import java.util.Scanner;

public class MethodEvenOrOdd {
	 
	   public static int checkEvenOrOdd(int num) {
		 if(num%2 ==0) {
			 
			 System.out.println("Number is Even");
		 }
		 else {

			 System.out.println("Number is Odd");
		 }
		 return num;
	 }
	
	   public static void main(String args[]) {
			
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number:");
		int num =sc.nextInt();
		
		checkEvenOrOdd(num);
		
		//System.out.println("Entered Number is:"+result);
	    sc.close();
	   }
}
