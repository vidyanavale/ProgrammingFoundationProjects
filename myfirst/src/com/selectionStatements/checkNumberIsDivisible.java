/*Accept the number and check whether it is divisible by 7 and 5;
 * 
 * */

package com.selectionStatements;

import java.util.Scanner;

public class checkNumberIsDivisible {

	public static void main(String args[]) {
		
		int number;
		
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the Number:");
		 number =sc.nextInt();
		 
		if(number % 7 ==0 && number % 5 ==0) {
			System.out.println("Number is Divisible by both 7 and 5");
		}
		else 
		{
			System.out.println("number is not Divisible by both 7 and 5");
		}
		sc.close();
	}
}
