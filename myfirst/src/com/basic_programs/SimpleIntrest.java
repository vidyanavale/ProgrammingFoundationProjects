
// write a program to calculate simple interest .
//Accept principle amount ,rate of interest and time for user 
package com.basic_programs;

import java.util.Scanner;

public class SimpleIntrest {
	
	public static void main(String arg[]) {
		
        Scanner sc = new Scanner(System.in);
        double principalAmt,rateofinterest,time;
        
        System.out.println("Enter the Principal amount: ");
        
        System.out.println("Enter the annual Rate of Interest (%): ");
       
        System.out.println("Enter the Time for user: ");
        
        principalAmt = sc.nextDouble();
        rateofinterest = sc.nextDouble();  
        time = sc.nextDouble();
        
        // Calculate Simple Interest standard formula: SI = (P * R * T) / 100

        double simpleInterest = (principalAmt * rateofinterest * time) / 100;
        
        
        System.out.print("Simple Interest on given Amount is: "+simpleInterest);
        
       sc.close();
        
	}

}
