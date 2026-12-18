package com.Array;

import java.util.Scanner;

public class PrintArray {
	
	public static void main(String args[]) {
		
		int a[] = {1,2,3,4,-9};
		System.out.println("Array elements are:");
		
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]+" ");
		}
		
		//Another syntax.		

		int n;
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number of Elements:");
		n =sc.nextInt();
		
		int b[] =new int[n];  //Array declaration

		System.out.println("Enter the elements");
		
		for(int i=0;i<n;i++) {
			
			b[i] =sc.nextInt();
		}
		
		System.out.println("Array elements of B is:");
				
			for(int i=0;i<b.length;i++) {
				System.out.println(b[i]+" ");
			}
			
			int sum=0;
			for(int i=0; i<n;i++) {
				sum =sum+b[i];
			}
		System.out.println("Sum OF Array B is:"+sum);
	
		sc.close();
	}

}
