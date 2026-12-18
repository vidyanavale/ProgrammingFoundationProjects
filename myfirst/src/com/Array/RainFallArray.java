package com.Array;

import java.util.Scanner;

public class RainFallArray {

	public static void main(String args[]) {
			
			double rainFall[] = new double[7];
			double  total =0.0,avg;
			Scanner sc =new Scanner(System.in);
			System.out.println("Enter RainFall of 7 days");
	
			for(int i = 0;i < 7; i++)
			{
				System.out.println("enter the rainfall for Day"+ (i + 1));
			    rainFall[i]=sc.nextDouble(); 
			    total =total+rainFall[i];		
			}
			avg =total/7;
		System.out.println("Total Rainfall of Week is:"+total);

		System.out.println("The Average Rainfall of Week is:"+avg);
	sc.close();	
	}
}
