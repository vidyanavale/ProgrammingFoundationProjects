// print diagonal elements from 2d of 3*3 matrix array.

package com.Array;

import java.util.Scanner;

public class PtrintDiagonalElements {

	public static void main(String[] args) {
	
		Scanner sc= new Scanner(System.in);
		int a[][] = new int[3][3];
		System.out.println("Enter the Matrix elements:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println(" Diagonal Elemts of MAtrix is:"); //a[0][0],a[1][1],a[2][2]
		for( int i=0;i<3;i++) {
			System.out.println(a[i][i]);  // 159 
		}
		sc.close();
	}
}
