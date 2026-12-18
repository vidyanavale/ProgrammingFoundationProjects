package com.Array;

import java.util.Scanner;

public class PritntIdentityMatrix {
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);	
		System.out.println(" enter the size of Matrix:");
		int n =sc.nextInt();
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i == j) {
					System.out.print("1 ");
				}
				else {
					System.out.print("0 ");
				}
				
			}
			System.out.println();
			sc.close();
		}
	}

}
