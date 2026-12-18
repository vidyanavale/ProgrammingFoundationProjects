package com.Array;

import java.util.Scanner;

public class SumofEachRowOfMatrix {

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		int [][]a =new int[3][3];
		System.out.println("Enter the Elements of Matrix:");
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++) {
				
				a[i][j]=sc.nextInt();
				
			}
			
		}
		System.out.println(" Display sum of Each Row:");
		int sum=0;
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++) 
			{
				sum=sum+a[i][j];	
			}
			
			System.out.println("Sum of Row "+(i+1)+" is :"+sum);
		}
		sc.close();		
	}
}
