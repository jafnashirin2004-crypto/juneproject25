package ClassWorkControlStatements;

import java.util.Scanner;

public class SmallestAmongThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number a:");
		int a=sc.nextInt();
		System.out.println("Enter second number b:");
		int b=sc.nextInt();
		System.out.println("Enter third number c:");
		int c=sc.nextInt();
		if(a < b && a < c) {
			System.out.println("smallest is a="+a);
		}
		else if(b < a && b < c) {
			System.out.println("smallest is b="+b);
		}
		else {
			System.out.println("smallest is c="+c);
		}

	}

}
