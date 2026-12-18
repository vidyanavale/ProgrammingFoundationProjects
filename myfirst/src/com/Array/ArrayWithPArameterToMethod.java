package com.Array;

import java.util.Scanner;

public class ArrayWithPArameterToMethod {
	
	public static String Search(int a[][],int num) {
				
		for(int i=0;i<3;i++) 
		{
			for(int j=0;j<3;j++) 
			{
				if(a[i][j]== num) {
					
					return "found at row :" +i+ " And column :"+j;
				}			
			}		
		}
		/*if(flag==1) {
			System.out.println("found at position");
		}else {
			System.out.println("number not found");
		}/*/
		//System.out.println();
		return "num not found";
	}
	public static void main(String[] args) {
		
		int a[][] =new int[3][3];
		int num;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Array Elements");
			
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++) 
			{
				a[i][j]=sc.nextInt();			
			}
		}
		System.out.println("Ente the number to search:");
		num =sc.nextInt();
		String result =Search(a,num);
		System.out.println(" Result :"+result);
		sc.close();
	}

}
