package Classworkbasicspkg;

import java.util.Scanner;

public class EvenOrNotUsingTernary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		//using ternary operator
		String result =(num % 2 == 0) ? "Even" : "Not Even";
		System.out.println(num + " is " + result);
		

	}

}
