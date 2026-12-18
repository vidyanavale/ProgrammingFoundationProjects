//  print first n terms of fibonacci series Accept the n from users. 

package com.loops;

import java.util.Scanner;

public class FibbonacciSeries {
	public static void main(String args[]) {
		
		int num,i=0,a=0,b=1,c;;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the n of terms: ");
		num =sc.nextInt();
		
		while(i<=num) {
			
			c=a+b;
			a=b;
			b=c;
			System.out.print(a);	
			i++;
		}
		
		
		sc.close();
		
	}

}
