//print factorial of no from with nested loop 4 to 7;

package com.loops;

public class NestedLoops {

	public static void main(String args[]) {
		
		
		int fact=1;
		for(int i=4;i<=7;i++) {
			
			 fact=1;
			//System.out.println("Facotrial of" +i);
			for(int j=1;j<=i;j++) {
				fact= fact*j;
				
				
				
			}System.out.println("Factorial of" +i+ "="+fact);
			
			
		}
		
		
		
	}
}
