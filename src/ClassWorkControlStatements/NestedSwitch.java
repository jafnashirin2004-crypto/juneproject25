package ClassWorkControlStatements;

import java.util.Scanner;

public class NestedSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.println("Select a School:");
        System.out.println("1. School of Computer Science");
        System.out.println("2. School of Business");
        System.out.println("3. School of Engineering");
        System.out.print("Enter your choice (1-3): ");
        int schoolChoice = sc.nextInt();

        switch (schoolChoice) {
            case 1:
                System.out.println("School of Computer Science selected.");
                System.out.println("a. Department of Informatics");
                System.out.println("b. Department of Machine Learning");
                System.out.print("Enter your choice (a/b): ");
                char csDept = sc.next().charAt(0);

                switch (csDept) {
                    case 'a':
                    case 'A':
                        System.out.println("You selected Department of Informatics.");
                        break;
                    case 'b':
                    case 'B':
                        System.out.println("You selected Department of Machine Learning.");
                        break;
                    default:
                        System.out.println("Invalid Department choice.");
                }
                break;

            case 2:
                System.out.println("School of Business selected.");
                System.out.println("a. Department of Commerce");
                System.out.println("b. Department of Purchasing");
                System.out.print("Enter your choice (a/b): ");
                char businessDept = sc.next().charAt(0);

                switch (businessDept) {
                    case 'a':
                    case 'A':
                        System.out.println("You selected Department of Commerce.");
                        break;
                    case 'b':
                    case 'B':
                        System.out.println("You selected Department of Purchasing.");
                        break;
                    default:
                        System.out.println("Invalid Department choice.");
                }
                break;

            case 3:
                System.out.println("School of Engineering selected.");
                System.out.println("a. Department of Mechanical Engineering");
                System.out.println("b. Department of Mechatronics Engineering");
                System.out.print("Enter your choice (a/b): ");
                char engDept = sc.next().charAt(0);

                switch (engDept) {
                    case 'a':
                    case 'A':
                        System.out.println("You selected Department of Mechanical Engineering.");
                        break;
                    case 'b':
                    case 'B':
                        System.out.println("You selected Department of Mechatronics Engineering.");
                        break;
                    default:
                        System.out.println("Invalid Department choice.");
                }
                break;

            default:
                System.out.println("Invalid School choice.");
        }

	}

}
