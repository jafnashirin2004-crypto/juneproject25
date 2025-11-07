package ClassroomWorkStrings;

import java.util.Scanner;

public class ReverseOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter any String: ");
        String str = sc.nextLine();

        
        String reversed = new StringBuilder(str).reverse().toString();

        System.out.println("The reverse of the string is: " + reversed);

	}

}
