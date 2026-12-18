package com.Array;

import java.util.Scanner;

public class checkIdentityMatrixOrNot {
	
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the rows and columns:");
		int r =sc.nextInt();
		int c =sc.nextInt();
		
		int [][]a= new int[r][c];
		
		System.out.println("enter the elements of matrix:");
		
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		boolean identity =true; //assumes it is identity matrix initially
		
		if(r!=c) {
			identity =false;
		}
		else {
			for(int i=0;i<r;i++) {
				for(int j=0;j<c;j++) {
					if(i==j && a[i][j] != 1) { //checks whether diagonal elements are different from 1
						identity =false;
					}
					else if(i != j && a[i][j] != 0) { //checks whether nonDiagonal elements are different from 0
						identity =false;
					}
					
				}
			}
		}if(identity) {
			System.out.println("Indentity Matrix");
		}
		else {
			System.out.println("not Indentity Matrix");
		}
		sc.close();
	}

}
