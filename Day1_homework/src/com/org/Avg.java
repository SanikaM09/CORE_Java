package com.org;
import java.util.Scanner;

public class Avg {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your name :");
		String name = sc.next();
		
	
		System.out.println("Enter English Subject marks :");
		int english = sc.nextInt();
		
		System.out.println("Enter Maths Subject marks :");
		int maths = sc.nextInt();
		
		System.out.println("Enter Science Subject marks :");
		int science = sc.nextInt();
		
		System.out.println("Entered name is :" +name);
		int avg = (english+maths+science)/3;
		System.out.println("Average of Three Subject is :" +avg);
	}

}
//Take the name and marks of 3 subjects as input and print the average of the student.