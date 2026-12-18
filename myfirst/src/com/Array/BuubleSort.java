package com.Array;

import java.util.Scanner;
public class BuubleSort {
	
	public static void main(String[] args) {
	
		Scanner sc =new Scanner(System.in);
		int n,i;
		System.out.println("Enter the size of array:");
		n= sc.nextInt();	
		int []a = new int[n];
		System.out.println("Enter the array elements:");
		for(i=0;i<n;i++) {
			a[i] = sc.nextInt();
		}	
		for(i=0;i<n-1;i++) { //pass bubbles sort
			{
			for(int j=0;j<n-1-i;j++) { 	
				if(a[j] > a[j+1]) {		
				int	temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp;
			
				}
			  }
			}	
		}		
		System.out.println("sorted elements are:"); //print sorted array
		for(int k=0;k<n;k++) {
			System.out.println(a[k]);
		}
	sc.close();
}

}
