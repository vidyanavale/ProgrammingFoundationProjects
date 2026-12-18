package com.Array;

import java.util.Scanner;

public class AddiitionOFArrays {

	public static void main(String args[]) {
		
		int n;
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the number of array Elements:");
		n = sc.nextInt();
		
		int a[]= new int[n];
		int b[]= new int[n];
		int c[]= new int[n];
		
		System.out.println("Enter the elements of first aaray A[]:");
		for(int i=0;i<n;i++) {
			 a[i]= sc.nextInt();
		}
		System.out.println("Enter the elements of Second aaray B[]:");
		for(int i=0;i<n;i++) {
			 b[i]= sc.nextInt();
		}
		System.out.println("REsult of Addition of C[]:");
		for(int i=0;i<n;i++) {
			c[i]=a[i]+b[i];
			System.out.println(+c[i]+ " ");
		}
		sc.close();
	}
}
