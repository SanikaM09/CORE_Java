package org.com;
import java.util.Scanner;

public class LargestAmong2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number one");
		int num1= sc.nextInt();
		System.out.println("Enter Number two");
		int num2= sc.nextInt();
		if(num1>num2) {
			System.out.println("Number 1 is Greater");
		}
		else {
			System.out.println("Number 2 is Greater");
		}
	}
}

//Largest Among two number