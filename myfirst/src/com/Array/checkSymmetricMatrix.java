//write a program to check whether the matrix is symmetric or not (Hint :Transpose = original)

package com.Array;

import java.util.Scanner;

public class checkSymmetricMatrix {
	public static void main(String[] args) {
		
		int n;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number of rows:");
		n=sc.nextInt();
		
		int [][]a = new int[n][n];
		System.out.println("Enter the matrix elements:");
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		boolean symmetric =true;
		//System.out.println("symmetric or not ?");
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(a[i][j] !=a[j][i]) 
				{
					symmetric =false;
					break;				
				}
			}
			if(!symmetric) {
				break;
			}
		}
		if(symmetric)
		{
			System.out.println("Matrix is Symmetric");
			
		}else
		{
			System.out.println("Matrix is not Symmetric");
		}
		
		sc.close();
	}

}
