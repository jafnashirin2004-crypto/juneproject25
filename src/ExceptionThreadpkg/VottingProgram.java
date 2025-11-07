package ExceptionThreadpkg;

import java.util.Scanner;

public class VottingProgram {

	public static void main(String[] args) throws AgeLimitException {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		if(age<=18) {
			throw new AgeLimitException("Invalid age");
			
		}
		else {
			System.out.println("welcome");
		}

	}

}
