// Accept a number from user and check whether it zero or not.

package com.selectionStatements;

import java.util.Scanner;

public class ZeroOrNot {
	
	public static void main(String args[]) {
		
		int num;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Number");
		num =sc.nextInt();
		
		if(num == 0) {
			System.out.println("Number is zero");
		}
		
		else {
			System.out.println("number is not zero");
		}
		sc.close();
		
 		
	}

}
