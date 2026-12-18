/*
 * A 
   A B 
   A B C 
   A B C D 

 * 
 * 
 */

package com.loops;

public class UseAskiCapital {

	public static void main(String args[]) {
		
		/*for(int i=1;i<=5;i++) {
			
			for(int j=1;j<=i;j++) {
				System.out.print((char)(64+i)+" ");
			}	
			System.out.println();
			
		}*/
		for(int i=1;i<=4;i++) {
			
			for(int j=65;j<=64+i;j++) {
				System.out.print((char)+j+" ");
				
			}
			System.out.println();
		}
	}
	
}
