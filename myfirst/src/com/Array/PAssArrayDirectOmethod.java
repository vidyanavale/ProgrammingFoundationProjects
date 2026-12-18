package com.Array;

import java.util.Scanner;

public class PAssArrayDirectOmethod {

	public static void display(int a[])
	{
		System.out.println("array Elements are:");
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i] +" ");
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
		display(a);
		sc.close();
	}
}