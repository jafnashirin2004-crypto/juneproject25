package methodsandconstructor;

import java.util.Scanner;

public class MultiplicationScannerWork {
	public int printTable(int n) {
		for(int i=1; i<=10; i++) {
			System.out.println(i+"*"+n+"="+(i*n));
		}
		return 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		MultiplicationScannerWork obj=new MultiplicationScannerWork();
		obj.printTable(num);

	}

}
