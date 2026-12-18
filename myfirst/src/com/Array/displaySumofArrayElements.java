// Accept the array and display sum of its all elements.

package com.Array;

import java.util.Scanner;

public class displaySumofArrayElements {
	
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);

		System.out.println("enter the number of array elemnts:");
		int n =sc.nextInt();
		int a[] =new int[n];
		System.out.println("enter the array elemnts:");
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<n;i++) {
			sum=sum+a[i];	
		}
		System.out.println("Sum array a[]: "+sum);
		sc.close();
	}
}
