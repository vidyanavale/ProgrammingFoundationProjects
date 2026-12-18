//Write a program to accept Employee id,name,basic salary and designation from user and display 
//it in following format as
/*
 * Emplyee ID:____
 *  Emplyee Name:____
 *  Basic salary:____ 
 * Deignation:___
 * */
 
/*After Accepting basic salary from user calculate net salary,gross salary of Employee
 * HRA is 20% of BS
 * DA is 40% of BS
 * PF is 10% of gross salary
 * Gross salary is BS+HRA+DA
 * Net Salary =Gross Salary-PF
 *   */
package com.basic_programs;

import java.util.Scanner;

public class EmployeeDetails {

	
	public static void main(String args[])
	
	{
		Scanner sc =new Scanner(System.in);
		int emp_id;
		String emp_name;
		double emp_sal,HRA,DA,PF,GrossSalary,NetSalary;
		String designation;
		System.out.println("Enter the Employee Id:");
		emp_id = sc.nextInt();
		System.out.println("Enter the Employee Name:");
		emp_name = sc.next();
		System.out.println("Enter the Basic salary:");
		emp_sal = sc.nextDouble();
		System.out.println("Enter the Designation:");  
	    designation =sc.next();
	    	  
	    HRA= emp_sal*0.2;              //HRA = 20%BS	      
	    DA =emp_sal*0.4;                //DA=40%BS   
	    PF =emp_sal*0.1;                //PF =10%BS
	    GrossSalary=HRA+DA+PF;          //  Gross salary is BS+HRA+DA
	    NetSalary= GrossSalary-PF;        //Net Salary =Gross Salary-PF
	    
	    
		System.out.println("Employee ID:"+emp_id);
		System.out.println("Employee Name:"+emp_name);
		System.out.println("Employee Salay:"+emp_sal);
		System.out.println("Employee Designation:"+designation);
		System.out.println(" Gross Salary of "+emp_name+"is: "+GrossSalary);
		System.out.println("Net Salary of "+emp_name+"is: "+NetSalary);
	    
		sc.close();
		
	}	
}