package com.selectionStatements;

import java.util.Scanner;

public class FindMinimum {
	
	public static void main(String args[]) {
		
		
	Scanner sc =new Scanner(System.in);
	
	System.out.println("Enter the numbers");
	int a =sc.nextInt();
	int b =sc.nextInt();
	
	if(a<b) {
		System.out.println("A is minimum");
	}
	else {
		System.out.println("B is Minimum");
	}
	sc.close();
	
		}

}
