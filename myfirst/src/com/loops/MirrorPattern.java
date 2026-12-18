package com.loops;

public class MirrorPattern {
	public static void main(String args[]) {
		

        // Outer loop to handle the number of rows
          for(int i=1;i<=5;i++) {
			
        	  // Inner loop 1: Prints the leading spaces
			for(int j=1;j<=5-i;j++) {
				System.out.print( " ");
			}
			// Inner loop 2: Prints the stars
			for(int k=1;k<=i;k++)
			{
				System.out.print( "*");
			}
		     // Move cursor to the next line after completing a row
			System.out.println();
		}
	}

}
