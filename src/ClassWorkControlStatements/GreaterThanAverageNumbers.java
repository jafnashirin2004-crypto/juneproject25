package ClassWorkControlStatements;

public class GreaterThanAverageNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1, 4, 17, 7, 25, 3, 100};

        System.out.print("Original Array:\n[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        
        double sum = 0;
        for (int num : arr) {
            sum += num;
        }
        double average = sum / arr.length;
        System.out.println("The average of the said array is: " + average);

        
        System.out.println("The numbers in the said array that are greater than the average are:");
        for (int num : arr) {
            if (num > average) {
                System.out.println(num);
            }
        }


	}

}
