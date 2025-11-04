package com.org;
import java.util.Scanner;

public class AreaOfCircle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Radius of Circle :");
		int r = sc.nextInt();
		double area = 3.14*r*r;
		System.out.println("Area of Circle for entered Number is :"+area);	
		
	}
}
