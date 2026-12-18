// write a program to search a number in an 2D array and display its position.

package com.Array;

import java.util.Scanner;

public class SearchNumberInMatrix {
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		int num;
		int a[][]=new int[3][3];
		System.out.println("Enter the array elements:");
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				a[i][j] =sc.nextInt();
			}
		}
		System.out.println("Enter the number to search from 2d array:");
		num =sc.nextInt();
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++)
			{
				if(a[i][j] == num)		{
					System.out.print(" Number found at position " +i+ "and " +j);
				}
				else {
					System.out.print(" number not found ");
				}			
			}
			System.out.println();
		}	
		sc.close();
		
	}

}
