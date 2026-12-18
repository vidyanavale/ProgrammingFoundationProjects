
//Accept two numbers from user and perform (+,-,*,/,%)
package com.basic_programs;

import java.util.Scanner;

public class ArithmeticOperations {
	
	public static void main(String args[]) {
		
		int a,b;
		
		Scanner sc = new Scanner(System.in); 
		
		System.out.println("Enter two Numbers :");
		a =sc.nextInt();
		b =sc.nextInt();
		
	int Addition = a+b;
	int subtraction=a-b;
	int multiplication =a*b;
	int Division =a/b;
	int Modulus =a%b;
	int percentage= (a/b)*100;
	System.out.println("Addition of two numbers is :"+Addition);

	System.out.println("subtraction of two numbers is :"+subtraction);

	System.out.println("multiplication of two numbers is :"+multiplication);

	System.out.println("Division of two numbers is :"+Division);
	System.out.println("Modulus of two numbers is :"+Modulus);
	
	System.out.println("percentage of two numbers is :"+percentage);	
		
		sc.close();
	}

}
