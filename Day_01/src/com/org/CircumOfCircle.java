package com.org;
import java.util.Scanner;

public class CircumOfCircle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Radius of Circle");
		int radius = sc.nextInt();
		
		double circum = 2*3.14*radius;
		
		System.out.println("Circumference of circle is :" +circum);
		
	}

}
