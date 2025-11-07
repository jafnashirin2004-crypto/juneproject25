package ClassWorkMethodsAndConstructor;

import java.util.Scanner;

public class MaxMinNumbers {
	// Method to find maximum
    public static int findMaximum(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }

    // Method to find minimum
    public static int findMinimum(int a, int b, int c) {
        int min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        return min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three numbers:");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        int maximum = findMaximum(num1, num2, num3);
        int minimum = findMinimum(num1, num2, num3);

        System.out.println("maximum = " + maximum);
        System.out.println("minimum = " + minimum);
   

	}

}
