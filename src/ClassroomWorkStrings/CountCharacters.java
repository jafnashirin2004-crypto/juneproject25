package ClassroomWorkStrings;

import java.util.Scanner;

public class CountCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter any String :");
        String str = sc.nextLine();
        
        int count = str.length();
        
        System.out.println("The total number of characters in a string is: " + count);

	}

}
