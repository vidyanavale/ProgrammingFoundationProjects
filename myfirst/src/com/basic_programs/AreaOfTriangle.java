package com.basic_programs;

import java.util.Scanner;

public class AreaOfTriangle {
	
	public static void main(String args[])
	{
	int b,h;
	float area;
	Scanner sc =new Scanner(System.in);
	
	System.out.println("enter the base and  height of Triangle:");
	
	b = sc.nextInt();
	h = sc.nextInt();
	area = (float) (b/h)/2;
	
	System.out.println("Area of Triangle is:" +area);
	
	sc.close();
}
}