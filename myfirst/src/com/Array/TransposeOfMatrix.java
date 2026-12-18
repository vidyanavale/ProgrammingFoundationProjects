// Write a transpose of matrix hintRows becomes columns.


package com.Array;

import java.util.Scanner;

public class TransposeOfMatrix {

	public static void main(String[] args) {
	
		Scanner sc= new Scanner(System.in);
		int a[][] = new int[3][3];
		System.out.println("Enter the Matrix elements:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("  Elemts of MAtrix is:"); 
		for( int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(a[i][j] + " ");
			}
			  System.out.println();// 159 
		}
		System.out.println("Transpose MAtrix is:"); 
		for( int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(a[j][i] + " ");
			}
			  System.out.println();// 159 
		}
		sc.close();
	}

}
