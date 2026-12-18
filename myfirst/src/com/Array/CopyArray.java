//Accept the from user and copy it into another array.

package com.Array;

import java.util.Scanner;

public class CopyArray {
	
	public static void main(String[] args) {
		
		int i,n;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the size of array:");
		n= sc.nextInt();
		
		int []a =new int[n];
		int []b =new int[n];
		System.out.println("enter the array elements:"); 
		
		//Accept the elements
		for(i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		//Copy array a[] to b[];
		for(i=0;i<n;i++) {
			b[i]=a[i];
		}
		System.out.println("Diplay copied array:B[]=");
		for(i=0;i<n;i++) {
			
			System.out.println( +b[i]);
		}
		sc.close();
	}

}
