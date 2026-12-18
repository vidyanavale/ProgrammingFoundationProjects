//Accept the Principal amount,rate of interest and time in years and
//calculate the total amount after simple interest (Amount= Pincipal +Simple Interest). p=I/(R*T) I=P*R*T

package com.basic_programs;

import java.util.Scanner;

public class SimpleInterest {
	public static void main (String args[]) {
		
		float principalAmt;
		float rateOfInterest;
		float time,SimpleInterest,Amount;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Principal Amount:");
		principalAmt =sc.nextFloat();
  
		System.out.println("Enter the Time Period:");	
		time =sc.nextFloat();
        
		System.out.println("Enter the Rate of Interest:");	
		rateOfInterest =sc.nextFloat();
		//SI = P*R*T/100;
		SimpleInterest = principalAmt*rateOfInterest*time/100;
		
		Amount =principalAmt+SimpleInterest;
		System.out.println("SimpleInterest on given Amount is:"+SimpleInterest);

		System.out.println("The Final Amount after Simple interest is:"+Amount);
		sc.close();
		
		
	}

}
