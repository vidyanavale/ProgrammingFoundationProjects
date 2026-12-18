package com.Array;

import java.util.Scanner;

public class SearchNumberInArray {
	public static void main(String args[]) {
			
			int n,i,flag=0;
			Scanner sc =new Scanner(System.in);
			
			System.out.println("Enter the size of aaray:");
		
			n=sc.nextInt();		
			int a[]= new int[n];
			System.out.println("Enter the array elemts:");
			{
			for(i=0;i<n;i++) {
				
				a[i]= sc.nextInt();
				}
			System.out.println("Enter the number to search in array:");
			int num =sc.nextInt();
			
			for(i=0;i<n;i++) {
				
				if(a[i]== num) {
					flag =1;
				break;
				}
			}
			if(flag==1) {
				System.out.println("found at position:"+(i+1));
			}else {
				System.out.println("number not found");
			}
			
			sc.close();
			}
		}
	}				