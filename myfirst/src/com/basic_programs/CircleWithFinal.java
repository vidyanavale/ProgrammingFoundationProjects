
// Accept the radius of a circle and calculate its circumference.(Make PI value as Final). 
package com.basic_programs;

import java.util.Scanner;

public class CircleWithFinal {

	public static void main(String args[])
{
		int r;
		final float PI =3.14f;
		float circumference;
		
		Scanner scanner =new Scanner(System.in);

		System.out.println("Enter the radius of circle:");
		 r =scanner.nextInt();
		 circumference=2*PI*r;
		 System.out.println("Circumference of circle is:"+circumference);
		 
		 scanner.close();
		
		
		}
}
