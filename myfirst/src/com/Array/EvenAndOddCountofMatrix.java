//Write a program to get the even and odd count of elements in a matrix.

package com.Array;

import java.util.Scanner;

public class EvenAndOddCountofMatrix {
	
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		
		int [][]a = new int[3][3];
		int even =0;
		int odd =0;
		System.out.println("Enter the matrix elements:");
		
		for(int i=0;i<3;i++) 
		{
			for(int j=0;j<3;j++) 
			{
				a[i][j]= sc.nextInt();
	
			}
		}
		//int max=a[0][0];
		for(int i=0;i<3;i++) 
		{
			for(int j=0;j<3;j++)
			{
				if(a[i][j] % 2==0) {
					even++;
			}	
			else 
			{
				odd++;
			}
		}
		}
		System.out.println("Even Elements are :"+even);
		System.out.println("Odd Elements are :"+odd);
		sc.close();
	}
}

