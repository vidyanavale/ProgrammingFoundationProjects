/* Accept the cost price and selling price from user and check whether profit or loss 
 * occured and how  much?
 * 
 * */


package com.selectionStatements;

import java.util.Scanner;

public class ProfitLoss {
	
	public static void main(String args[]) {
		
		double costPrice,sellingPrice,profit,loss;
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter the Cost price");
		costPrice =sc.nextDouble();

		System.out.println("Enter the Selling price");
		sellingPrice =sc.nextDouble();
		
		
		if(sellingPrice>costPrice) {
			
			profit= sellingPrice-costPrice;
			System.out.println("It is profit of:"+profit);
		}
		else {
			loss= costPrice-sellingPrice;
			System.out.println("It is loss of:"+loss);
		}
		sc.close();
		
	}

}


