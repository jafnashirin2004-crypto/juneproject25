package methodsandconstructor;

import java.util.Scanner;

public class Addition {
	// function with return type and with parameter
	public int sum(int a, int b, int c) {
		int add = a + b + c;
		return add;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Addition ob=new Addition();
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter first number:");
		int num1=scan.nextInt();
		System.out.println("Enter second number:");
		int num2=scan.nextInt();
		System.out.println("Enter third number:");
		int num3=scan.nextInt();
		
		System.out.println(ob.sum(num1,num2,num3));

	}

}
