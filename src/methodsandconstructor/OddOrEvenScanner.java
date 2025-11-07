package methodsandconstructor;

import java.util.Scanner;

public class OddOrEvenScanner {
	
	public void check(int n) {
		if(n%2==0) {
			System.out.println(n+"is Even");
		}
		if(n%2!=0) {
			System.out.println(n+"is Odd");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		OddOrEvenScanner obj=new OddOrEvenScanner();
		obj.check(num);

	}

}
