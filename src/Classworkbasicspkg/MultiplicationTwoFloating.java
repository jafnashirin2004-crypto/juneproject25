package Classworkbasicspkg;

import java.util.Scanner;

public class MultiplicationTwoFloating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a first floating number :");
		float num1=sc.nextFloat();
		System.out.println("enter a second floating number :");
		float num2=sc.nextFloat();
		float mul=num1 * num2;
		System.out.println("Multiplication of two floating number is :"+mul);

	}

}
