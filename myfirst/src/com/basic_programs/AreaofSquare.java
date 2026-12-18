//Accept the side of a square and calculate its area and perimeter

package com.basic_programs;

import java.util.Scanner;

public class AreaofSquare {

	public static void main(String arg[]) {
		
		int side,perimeter;
		double area;
		Scanner scanner = new Scanner(System.in);
		
		
		System.out.println("Enter the side of square:");
		side =scanner.nextInt();
		area =side*side;
		perimeter=4*side;
		System.out.println("Area of square:"+area);
		System.out.println("Perimeter of square:"+perimeter);
	 scanner.close();
		
		
	}
}
