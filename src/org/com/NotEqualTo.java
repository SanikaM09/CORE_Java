package org.com;
import java.util.Scanner;

public class NotEqualTo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();
		if(num!=10) {
			System.out.println("condition is True");
		}
		else {
			System.out.println("condition is False");
		}
		
	}

}
