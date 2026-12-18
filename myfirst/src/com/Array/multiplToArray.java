package com.Array;

import java.util.Scanner;

public class multiplToArray {
	public static void main(String[] args) {
		
		int i,n;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the size of array:");
		n= sc.nextInt();
		
		int []a =new int[n];
		
		System.out.println("enter the array elements:"); 
			//Accept the elements
		for(i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		//multiply array a[] by 3;
		for(i=0;i<n;i++) {
			a[i]=3*a[i];
		}
		System.out.println("Diplay result array:a[]=");
		for(i=0;i<n;i++) {
			
			System.out.println( +a[i]);
		}
		sc.close();
	}

}
