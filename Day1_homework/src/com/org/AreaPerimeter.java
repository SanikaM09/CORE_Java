package com.org;
import java.util.Scanner;

public class AreaPerimeter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length of Rectangle:");
		int len=sc.nextInt();
		System.out.println("Enter width of Rectangle:");
		int width=sc.nextInt();
		double area = len*width;
		double perimeter= (len + width)*2;
		System.out.println("Area of Rectangle = " +area);
		System.out.println("Perimeter(p) of Rectangle = " +perimeter);	
	}
}

//Write a program to calculate the area and perimeter of the rectangle. (P = (L + W) × 2)