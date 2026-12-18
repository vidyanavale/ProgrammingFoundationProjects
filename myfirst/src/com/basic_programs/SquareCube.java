
// Accept number from user and find square and cube of it
package com.basic_programs;

import java.util.Scanner;

public class SquareCube {
	public static void main(String args[]) {
		
		int num;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number:");
		
		num =sc.nextInt();
		int square=num*num;
		int cube =num*num*num;
		System.out.println("Square of a number is:"+square+"\nCube of the Number is:"+cube);
		sc.close();
	}
	
	

}
