package ClassWorkMethodsAndConstructor;

import java.util.Scanner;

public class VotingEligibility {
	public static void checkEligibility(int age) {
        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
            int wait = 18 - age;
            System.out.println("Sorry, You can vote after " + wait + " years.");
        }
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Please enter your age: ");
        int age = sc.nextInt();

        checkEligibility(age);

	}

}
