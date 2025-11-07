package ClassWorkControlStatements;

import java.util.Scanner;

public class GreatestOfThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter first number:");
		int a=sc.nextInt();
		System.out.println("enter second number:");
		int b=sc.nextInt();
		System.out.println("enter third number:");
		int c=sc.nextInt();
		int greatest;
		if(a>=b && a>=c) {
			greatest=a;
		}
		else if(b>=a && b>=c) {
			greatest=b;
		}
		else {
			greatest=c;
		}
		System.out.println("The greatest is :"+greatest);

	}

}
