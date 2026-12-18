// accept radius of circle  and calculate area and circumference of circle
package com.basic_programs;

import java.util.Scanner;

public class Circle {
	
	public static void main(String args[])
	{
		int r;
		float area;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("enter the radius of Circle:");
		r = sc.nextInt();
		area = (float) (3.14*r*r);
		double circumference=2*3.14*r;
		System.out.println("Area of Circle is:" +area);

		System.out.println("circumference of Circle is:" +circumference);
		
		sc.close();
		
	}

}
