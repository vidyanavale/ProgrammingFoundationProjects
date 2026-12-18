package com.loops;

public class nestedLoopMultiplicationTable {
	
	public static void main(String args[]) {
		
		int result;
		for(int i=2;i<=5;i++) {
			
			System.out.println("Table of"+i);
			for(int j=1;j<=10;j++) {
				
				result=i*j;
				System.out.println(result);
			}
		}
	}

}
