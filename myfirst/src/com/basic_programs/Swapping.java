
// Accept two numbers from user and swap them with using third variable
package com.basic_programs;

import java.util.Scanner;

public class Swapping {

	public static void main(String args[])
	{
	int a,b,temp;
	
	Scanner sc =new Scanner(System.in);
		
	System.out.println("enter the two numbers to swap:");
	a= sc.nextInt();
	b=sc.nextInt();
	
	temp=a;
	a=b;
	b=temp;

	System.out.println("Result after swapping is:a=" +a+ "b=" +b);
	sc.close();
	
	
	}
}
