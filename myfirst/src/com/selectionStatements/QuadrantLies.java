//Accept x,y coordinates of a point and check in which quadrant it lies.

package com.selectionStatements;

import java.util.Scanner;

public class QuadrantLies {

	public static void main(String arg[]) {
		
		int x,y;
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the co-ordinates x and y:");
		x=sc.nextInt();
		y=sc.nextInt();
		
		if(x>0 && y>0) {
			System.out.println("x and y lies in First Quadrant");
		}
		else if(x<0 && y>0) {
			System.out.println("x and y lies in Second Quadrant");
		}
		else if(x<0 && y<0){
			System.out.println("x and y lies in Third Quadrant");
			
		} 
		else if(x>0 && y<0) {
			System.out.println("x and y lies in Fourth Quadrant");
			
		}
		else {
			System.out.println("x and y lies in origin of Quadrant ");
		}
		sc.close();
	}
}
