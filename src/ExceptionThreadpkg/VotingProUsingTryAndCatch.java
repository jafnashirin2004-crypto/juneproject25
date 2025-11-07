package ExceptionThreadpkg;

import java.util.Scanner;

public class VotingProUsingTryAndCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Age:");
		int age=sc.nextInt();
		try {
			if(age<=18) {
				throw new AgeLimitException("Invalid age");
			}
			else {
				System.out.println("welcome");
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("Hi");

	}

}
