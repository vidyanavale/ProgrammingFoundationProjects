package com.Array;

import java.util.Scanner;

public class EvenFromTwoD {

	public static void main(String[] args) {
		
		int a[][] =new int[3][3];
		Scanner sc =new Scanner(System.in);	
		System.out.println("Enter the Elements");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				a[i][j]=sc.nextInt();	
			}
		}
	System.out.println("Matrix is:"); //print matrix	
	for(int i=0;i<3;i++) {
		for(int j=0;j<3;j++) {		
		if(a[i][j]%2 ==0) {
			System.out.print(a[i][j]+" ");
			}
		}
		//System.out.println();
		}	
	sc.close();
}
}
