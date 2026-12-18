//Accept two numbers to interchange them without using third variable

package com.basic_programs;

import java.util.Scanner;

public class SwappingWithoutThirdVariable {

	public static void main(String args[])
	{
	int a,b;
	
	Scanner sc =new Scanner(System.in);
		
	System.out.println("enter the two numbers to swap:");
	a= sc.nextInt();
	b=sc.nextInt();
	
	a= a+b;
	b=a-b;
	a=a-b;

	System.out.println("Result after swapping is:a=" +a+ " and b=" +b);
	sc.close();
	
	
	}
}
