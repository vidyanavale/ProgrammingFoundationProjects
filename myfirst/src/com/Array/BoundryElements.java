
//  write a program to print boundary elements of matrix;
package com.Array;

import java.util.Scanner;

public class BoundryElements {
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		//System.out.println("Enter the number of Elements:");
		
		int a[][]=new int[3][3];
		System.out.println("Enter the array elements:");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				a[i][j] =sc.nextInt();
			}
		}
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++)
			{
				if(i==0 || i==2 || j==0 || j==2)
				{
					System.out.print(a[i][j]+" ");
				}
				else {
					System.out.print("  ");
				}			
			}
			System.out.println();
		}	
		sc.close();
		
	}

}
