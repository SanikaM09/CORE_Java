package com.org;
import java.util.Scanner;

public class GrossSalary {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee Name :");
		String Ename= sc.next();
		System.out.println("Enter your basic salary");
		int BasicSalary = sc.nextInt();
		double Bonus = 0.40*BasicSalary;
		double Gross = BasicSalary+Bonus;
		System.out.println("Entered Employee Name is :" +Ename);
		System.out.println("Enterd Basic Salary is :" +BasicSalary);
		System.out.println("Bonus Recieved is :" +Bonus);
		System.out.println("The gross salary by adding 40% bonus is :" +Gross);		
		
	}

}

//Take the name and basic salary of employee and print the gross salary by adding 40% bonus.