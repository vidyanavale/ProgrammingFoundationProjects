// Largest Elements from the matrix.

package com.Array;

import java.util.Scanner;

public class LargesElementsInMAtrix {
	
	public static void main(String[] args) {
			
		Scanner sc =new Scanner(System.in);
		
		int [][]a = new int[3][3];
		System.out.println("Enter the matrix elements:");
		
		for(int i=0;i<3;i++) 
		{
			for(int j=0;j<3;j++) 
			{
				a[i][j]= sc.nextInt();
	
			}
		}
		int max=a[0][0];
		for(int i=0;i<3;i++) 
		{
			for(int j=0;j<3;j++)
			{
				if(a[i][j]>max)
					max =a[i][j];
			}		
		}
		System.out.print( " Max number" +max);	
		sc.close();
	}
}
