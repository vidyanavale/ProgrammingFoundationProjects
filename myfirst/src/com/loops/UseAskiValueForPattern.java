// Draw following pattern with nested for loops
/*
 * a
 * b b
 * c c c 
 * d d d d
 */

package com.loops;

public class UseAskiValueForPattern {


public static void main(String args[]) {
		
		for(int i=1;i<=4;i++) {
			
			for(int j=1;j<=i;j++) {
				
				System.out.print( (char)(96+i)+" ");
			}
			System.out.println();
		}
	}
}
