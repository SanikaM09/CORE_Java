package org.com;
import java.util.Scanner;

public class AgeInput {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter candidate age");
		int age = sc.nextInt();
		if(age>=18) {
			System.out.println("Candidate can Vote");
		}
		else {
			System.out.println("Candidate cannot Vote");
		}
	}
}
