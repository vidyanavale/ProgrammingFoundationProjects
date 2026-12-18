package com.Array;

import java.util.Scanner;

public class ArrayTomethods {

	public static void display(int x)
	{
		System.out.println(x +" ");
	}
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		int n,i;
		System.out.print("Enter the size of array:");
		n= sc.nextInt();
		
		int []a = new int[n];
		System.out.println("Enter the array elements:");
		for(i=0;i<n;i++) {
			a[i] = sc.nextInt();
		}
		System.out.println("array Elements are:");
		for(i=0;i<n;i++) {
			display(a[i]);
		}
		sc.close();
	}
}
