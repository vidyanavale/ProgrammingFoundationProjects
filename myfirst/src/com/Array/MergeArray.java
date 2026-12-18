 package com.Array;

import java.util.Scanner;

public class MergeArray {
	public static void main(String[] args) {
			
		int i,n,m;
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the size of first array:");
		n=sc.nextInt();

		System.out.println("Enter the size of second array:");
		m=sc.nextInt();
		int []a =new int[n];
		int []b =new int[m];
		int []c =new int[n+m];
		System.out.println("Enter the Element of A:");
		for(i=0;i<n;i++) {	
			a[i]= sc.nextInt();
		}	
		System.out.println("Enter the Elements of B:");
		for(i=0;i<m;i++) {
			
			b[i]= sc.nextInt();
		}
		//Merge two arrays
		System.out.println("merged result Of a[]+b[] is: c[]");
		for(i=0;i<n;i++) {
			c[i]=a[i];
			}
		for(i=0;i<m;i++) {
			c[n+i] =b[i];
	 	}
		System.out.println("Merged Array:");
		for(i=0;i<c.length;i++) {
			System.out.print(c[i] + " ");
		}
		
		sc.close();	
	}
}

