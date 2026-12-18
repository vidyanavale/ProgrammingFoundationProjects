/* Accept the two numbers from users and pass to the function and find it is positive or negative 
	 * print the result in main function*/
package com.methods;
import java.util.Scanner;

public class MethodPositiveOrNegative {
		
	static int checkPositiveOrNegative(int num) {
		
		if(num>0) {
			System.out.println("Number is positive number");
		
		}else {
			System.out.println("Number is negative number");
		
		}	
		return num;
	}
	 public static void main(String args[]) {
			
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Number:");
		int num=sc.nextInt();
				
		int result= checkPositiveOrNegative(num);

		System.out.println("number is:"+result);
	    sc.close();
		}
}
