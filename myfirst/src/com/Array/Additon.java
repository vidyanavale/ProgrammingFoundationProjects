package com.Array;

import java.util.Scanner;

public class Additon {
	public static void main(String args[]) {
		
		int n,i;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the number of Elements:");
		n =sc.nextInt();
		
		int b[] =new int[6];
		
		System.out.println("Enter the Elements of Array:");
		
		for(i=0;i<n;i++)
		{
			b[i] = sc.nextInt();
		}
		System.out.println("Elements of Array B is:");
		for(i=0;i<n;i++) {
			System.out.println(" "+b[i]);
		}
		int sum=0;
		for(i=0;i<n;i++) {
			
			sum=sum+b[i];
			
		}
		System.out.println("Sum of Array Elements is:"+sum);
		
		sc.close();
	}

}
