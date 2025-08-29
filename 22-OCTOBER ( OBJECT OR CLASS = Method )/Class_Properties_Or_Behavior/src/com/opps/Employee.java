/*
 Write a Program on OOPs to define Employee class properties and behaviour.

properties :
employeeId : int
employeeName : String
employeeSalary : double

Initialize these properties with the help of Methods using Scanner class not by using Object reference.

behavior:
setEmployeeData() : public void
getEmployeeData() : public void
 */

package com.opps;

import java.util.Scanner;

public class Employee 
{
     int employeeId;
     String employeeName;
     double employeeSalary;
     
     public void setEmployeeData()
     {
    	 Scanner sa =  new Scanner(System.in);
	      
	      System.out.print("Enter your employee Id :");
	      employeeId = sa.nextInt();
	      System.out.print("Enter your employee Name :");
	      employeeName = sa.next();
	      System.out.print("Enter your employee Salary :");
	      employeeSalary = sa.nextDouble();
     }
     
     public void getEmployeeData()
     {
    	System.out.println("Employee id is :"+employeeId); 
     	System.out.println("Employee name is :"+employeeName);
     	System.out.println("Employee salary is :"+employeeSalary);
     }
}
