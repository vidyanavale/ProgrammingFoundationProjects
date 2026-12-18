// write a function to calculate Area of Circle,Area of Triangle and Area of Rectangle
//using menu driven program(use switch case and functions).

package com.methods;

import java.util.Scanner;

public class MethodArea {
	
		public static double AreaofCircle(double r) {
			
			return  Math.PI * r * r;
	
		}	
       public static double AreaofTriangle(double b,double h) {
			
			return 0.5 *b*h;
		}
       public static double AreaofRectangle(double l,double br) {
    	   
    	   return l * br;
	
       }
	  public static void main(String args[]) {
			
			Scanner sc =new Scanner(System.in);
			
			System.out.println("Menu: \n 1.Circle \n 2.Triangle \n 3.Rectangle\n 4.Exit");
			System.out.println("Enter Your Choice:");
			int choice =sc.nextInt();
						
			switch(choice) {
			
			case 1:
					System.out.println("Enter the Radius of Circle:");
					double r =sc.nextDouble();		
					System.out.println("Area of Circle is:"+ AreaofCircle(r));
					break;
			case 2: 
					System.out.println("Enter the Height of Triangle:");
					double h =sc.nextDouble();
					System.out.println("Enter the base of Triangle:");
					double b =sc.nextDouble();	
					System.out.println("Area of Triangle is:"+AreaofTriangle(b,h));
					break;
			case 3: 
					System.out.println("Enter the lenght of Rectangle:");
					double l =sc.nextDouble();
					System.out.println("Enter the breadth of Rectangle:");
					double br =sc.nextDouble();
					System.out.println("Area of Rectangle is:"+AreaofRectangle(l,br));
					break;
			case 4: System.exit(0);
					break;
			default: System.out.println("Invalid Choice.");
					break;
			}
			sc.close();
	  }
}
