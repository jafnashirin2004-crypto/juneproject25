package ClassWorkControlStatements;

import java.util.Scanner;

public class BloodDonations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter age:");
		int age=sc.nextInt();
		System.out.println("Enter weight:");
		int weight=sc.nextInt();
		if(age>=18) {
			if(weight >=50) {
				System.out.println("Eligible to donate blood");
			}
			else {
				System.out.println("Not eligible to donate blood");
			}
		}
			
			
		

	}

}
