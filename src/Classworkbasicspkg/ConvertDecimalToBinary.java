package Classworkbasicspkg;

import java.util.Scanner;

public class ConvertDecimalToBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Input the Decimal Number :");
		int num=sc.nextInt();
		String binary=Integer.toBinaryString(num);
		System.out.println("binary number is :"+binary);

	}

}
