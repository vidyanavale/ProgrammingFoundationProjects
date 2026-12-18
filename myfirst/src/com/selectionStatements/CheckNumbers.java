

// Accept the numbers and find the least/minimum number from it;

//
package com.selectionStatements;

import java.util.Scanner;

public class CheckNumbers {

	public static void main(String args[]) {
		
		int a,b,c;
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the Three numbers:");
		 a=sc.nextInt();
		 b=sc.nextInt();
		 c=sc.nextInt();
		 if(a<b && a<c) {
			 System.out.println(" a is Least/minimum number :"+a);
		 }
		 else if(b<a && b<c) {
			 System.out.println(" b is Least/minimum number :"+b);
		 }
		 else {
			 System.out.println("c is least/minimum number :"+b);
		 }
		 sc.close();
	}
}
