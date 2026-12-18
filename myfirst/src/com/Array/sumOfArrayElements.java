package com.Array;
import java.util.Scanner;

public class sumOfArrayElements {
	
	public static void main(String args[]) {
		
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter the number of array Elemts");
	 int n =sc.nextInt();
	 
		int b[] =new int[n];
		System.out.println("Enter the array of elements");
		
		for(int i=0;i<=n;i++) {
			
			b[i] =sc.nextInt();
		}
	    System.out.println("Array Elements are:");
		for(int i=0;i<n;i++) {
			System.out.println(b[i]+" ");
		}
		//Sum of Array 
	
		int sum=0;
		for(int i=0;i<=n;i++) {	
			sum=sum+b[i];
		}
		System.out.println("Sum of Array is:"+sum);
		sc.close();	 
}
}
