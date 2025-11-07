package ClassroomWorkStrings;



public class SwapTwoString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "Good";
        String str2 = "Morning";

        System.out.println("Before Swap:");
        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);

        // Swap using a temporary variable
        String temp = str1;
        str1 = str2;
        str2 = temp;

        System.out.println("\nAfter Swap:");
        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
	}

}
