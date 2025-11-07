package ControlStatements;

public class NestedIfStatements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=19;
		if(num%2==0) {
			if(num>0) {
				System.out.println("the given number is even and positive");
			}
			else {
				System.out.println("the given number is even and negative");

			}
		}
		else {
			System.out.println("the given number is odd");

		}

	}

}
