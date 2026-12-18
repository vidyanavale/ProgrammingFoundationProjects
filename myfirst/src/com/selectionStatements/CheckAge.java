package com.selectionStatements;

import java.util.Scanner;

public class CheckAge {

	public static void main(String args[] ) {
		
		int age;
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the Age");
		age =sc.nextInt()
;
		if(age>=18) {
			System.out.println("Your Eligible for Voting");
		}
		else {
			System.out.println("Your not Eligible for Voting");
		}
		
		sc.close();
	}
}
