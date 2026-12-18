//Matrix Addition: write a Program to add two matrices and display the resultant matrix.

package com.Array;

import java.util.Scanner;

public class AdditionOfMatrix {

	public static void main(String[] args) {
		
			int a[][] =new int[3][3];
			int b[][] =new int[3][3];
			int c[][] =new int[3][3];
			Scanner sc =new Scanner(System.in);	
			System.out.println("Enter the Elements of first Array");
			for(int i=0;i<3;i++) {
				for(int j=0;j<3;j++) {
					a[i][j]=sc.nextInt();	
				}
			}
			System.out.println("Enter the Elements of second array");
			for(int i=0;i<3;i++) {
				for(int j=0;j<3;j++) {
					b[i][j]=sc.nextInt();	
				}
			}
				System.out.println("Resultant matrix is:");
		 //print matrix	
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {		
			c[i][j] = a[i][j]+b[i][j];

			System.out.print(c[i][j]+" ");
			}
			
			System.out.println();
			}	
		sc.close();
	}
}
