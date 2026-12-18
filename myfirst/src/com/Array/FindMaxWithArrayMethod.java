package com.Array;

import java.util.Scanner;

public class FindMaxWithArrayMethod {

	public static void findMax(int a[])
	{
		int max=a[0];
		System.out.println("array Elements are:");
		for(int i=0;i<a.length;i++) {
			if(a[i]>max)
				max =a[i];
		     System.out.print( " Max number" +max);
		}	
	}
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		int n,i;
		System.out.println("Enter the size of array:");
		n= sc.nextInt();
		
		int []a = new int[n];
		System.out.println("Enter the array elements:");
		for(i=0;i<n;i++) {
			a[i] = sc.nextInt();
		}
		findMax(a);
		sc.close();
		}
}
