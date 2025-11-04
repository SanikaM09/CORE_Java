package com.org;
import java.util.Scanner;

public class AreaOfRectangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Length of Rectangle:");
		int length = sc.nextInt();
		
		System.out.println("Enter Width of Rectangle :");
		int width = sc.nextInt();
		
		
		double area = length*width;
		
		System.out.println("Area of Triangle is :" +area);	
	}

}
