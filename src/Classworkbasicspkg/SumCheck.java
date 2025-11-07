package Classworkbasicspkg;

import java.util.Scanner;

public class SumCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Input the first number:");
		int a=sc.nextInt();
		System.out.println("Input the second number:");
		int b=sc.nextInt();
		System.out.println("Input the third number:");
		int c=sc.nextInt();
		boolean result=(a + b == c) || (b + c == a) || (c + a == b);
		System.out.println("the result is: "+ result);

	}

}
