package com.Array;

import java.util.Scanner;

public class SubstractionOfArrays {

	public static void main(String[] args) {
		
		int i,n;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the size of arrays:");
		n=sc.nextInt();
		
		int []a =new int[n];
		int []b =new int[n];
		int []c =new int[n];
		System.out.println("Enter the Element of A:");
		for(i=0;i<n;i++) {
			
			a[i]= sc.nextInt();
		}
		System.out.println("Enter the Elements of B:");
		for(i=0;i<n;i++) {
			
			b[i]= sc.nextInt();
		}
		//int sub=0;
		System.out.println("Subtraction Of a[]-b[] is: c[]");
		for(i=0;i<n;i++) {
			c[i]=a[i]-b[i];
			System.out.println(c[i]+" ");
		}
		sc.close();
		
 	}
}
