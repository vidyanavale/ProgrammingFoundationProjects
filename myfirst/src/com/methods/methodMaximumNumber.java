/* Accept the two numbers from users and pass to the function and find the maximum from and 
 * print the result in main function*/

package com.methods;

import java.util.Scanner;

public class methodMaximumNumber {
	
	static int findTheMaximum(int a,int b) {
		
		if(a>b) {
			System.out.println("A is Greater");
			return a;
		}else {
			System.out.println("B is Greater");
			return b;
		}	
	}
	 public static void main(String args[]) {
			
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the first number:");
		int a =sc.nextInt();
		
		System.out.println("Enter the second number:");
		int b =sc.nextInt();
		
		int result=  findTheMaximum(a,b);

		System.out.println("Maximum number is:"+result);
	    sc.close();
		}
}
