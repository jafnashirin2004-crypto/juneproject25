package ClassWorkControlStatements;

public class PatternsWork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("Pattern 1:");
	        for (int i = 1; i <= 4; i++) {
	            for (int j = 1; j <= 10; j++) {
	                System.out.print("*");
	            }
	            System.out.println();
	        }
	        System.out.println("\nPattern 2:");
	       
	        for (int i = 1; i <= 5; i++) {
	            for (int j = 1; j <= i; j++) {
	                System.out.print("*");
	            }
	            System.out.println();
	        }
	        System.out.println("\nPattern 3:");
	        
	        for (int i = 1; i <= 5; i++) {
	            for (int j = 5; j > i; j--) {
	                System.out.print(" ");
	            }
	            for (int k = 1; k <= i; k++) {
	                System.out.print("*");
	            }
	            System.out.println();
	        }
            System.out.println("\nPattern 4:");
	        int rows = 5;
	        for (int i = 1; i <= rows; i++) {
	            for (int j = rows; j > i; j--) {
	                System.out.print(" ");
	            }
	            for (int k = 1; k <= (2 * i - 1); k++) {
	                System.out.print("*");
	            }
	            System.out.println();
	        }

	}

}
