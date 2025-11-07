package ClassWorkControlStatements;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Armstrong numbers between 1 and 500 are:");

        for (int num = 1; num <= 500; num++) {
            int sum = 0;
            int temp = num;

            while (temp != 0) {
                int digit = temp % 10;
                sum += digit * digit * digit; 
                temp /= 10;
            }

            if (sum == num) {
                System.out.println(num);
            }
        }

	}

}
