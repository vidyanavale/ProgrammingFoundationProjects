//Accept the side of cube and calculate its total surface area (Area=6 *side*side);


package com.basic_programs;

import java.util.Scanner;

public class CubeSurfaceArea {

	public static void main(String arg[]) {
		
		Scanner sc = new Scanner(System.in);
		
		int side;
		double TotalSurfaceArea;
		
		System.out.println("Enter the side of Cube:");
		side=sc.nextInt();
		
		TotalSurfaceArea=6*side*side;
		
		System.out.println("Total Surface Area of Cube is:"+TotalSurfaceArea);
		
		sc.close();
		
	}
	
}
