// Write a Java program to find sum of all elements in a 2D array;

package com.Array;

import java.util.Scanner;

public class sumOfTwoDArrayElements {
	
	public static void main(String[] args) {
		
		
		Scanner sc =new Scanner(System.in);
		
		int a[][] =new int[3][3];
		
		System.out.print("Enter the elements of matrix:");
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {		
				a[i][j]=sc.nextInt();
			}
		}
	//	System.out.println("2dMAtrix is:");
		int sum=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				sum=sum+a[i][j];
				//System.out.print(a[i][j]+ " ");
			}
		//	System.out.println();
		}
		System.out.println("Sum of 2D Matrix is:"+sum);
		sc.close();
		
	}

}
