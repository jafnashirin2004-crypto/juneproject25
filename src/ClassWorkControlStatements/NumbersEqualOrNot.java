package ClassWorkControlStatements;

import java.util.Scanner;

public class NumbersEqualOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int n1=sc.nextInt();
		System.out.println("Enter second number:");
		int n2=sc.nextInt();
		System.out.println("Enter third number:");
		int n3=sc.nextInt();
		System.out.println("Enter fourth number:");
		int n4=sc.nextInt();
		if(n1==n2 && n2==n3 && n3==n4) {
			System.out.println("Numbers are equal!");
		}
		else {
			System.out.println("Numbers are not equal!");
		}
		
		
		
		

	}

}
