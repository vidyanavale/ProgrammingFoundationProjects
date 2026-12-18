
//Accept  a number from user and check whether it is even or odd
package com.selectionStatements;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String args[]) {
		
		int num;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number:");
		num= sc.nextInt();
		
		if(num %2 ==0) {
			System.out.println("number is even");
		}
		else {
			System.out.println("number is odd");
		}
		
		sc.close();
		
		
	}
}
