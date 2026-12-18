//Accept two number and find maximum number

package com.selectionStatements;

import java.util.Scanner;

public class CheckMaxNumber {
	public static void main(String args[]) {
		
		int a,b;
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter two numbers");
		a =sc.nextInt();
		b=sc.nextInt();
		if(a>b)
		{
			System.out.println("A is Maximum number:"+a);
		}
		else if(b>a) {
			System.out.println("B is Maximum number:"+b);
		}
		else {
			System.out.println("Both A and B are Equal");
		}
		
		sc.close();
		
	}

}
