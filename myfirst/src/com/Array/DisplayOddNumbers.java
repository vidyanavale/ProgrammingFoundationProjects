package com.Array;

import java.util.Scanner;

public class DisplayOddNumbers {

	public static void main(String[] args) {
		
		int n,i;
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the size of aaray:");
		n= sc.nextInt();
		
		int a[] =new int[n];
		
		System.out.println("Enter the array elemtns");
		for(i=0;i<n;i++) {
			a[i] =sc.nextInt();
		}
		System.out.println("Print odd number from array:");
		for(i=0;i<n;i++) {
		if(a[i]%2 !=0)
		{
			System.out.println(a[i] +" ");
		}
		}
		sc.close();
	}
}
