package ClassWorkControlStatements;

import java.util.Scanner;

public class NestedIfCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:");
		int num=sc.nextInt();
		if(num<=100) {
			System.out.println("Less than or equal to 100");
			if(num>=50) {
				System.out.println("Greater than or equal to 50");
			}
			else {
				System.out.println("Less than 50");
			}
		}
		else {
			System.out.println("Greater than 100");
		}

	}

}
