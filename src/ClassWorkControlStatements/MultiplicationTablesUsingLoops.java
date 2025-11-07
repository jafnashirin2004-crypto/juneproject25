package ClassWorkControlStatements;

public class MultiplicationTablesUsingLoops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//using for loop
		System.out.println("Multiplication table of 24:");
		for(int i=1; i<=10; i++) {
			System.out.println("24 x "+ i + " = "+(24 * i));
		}
		//using while loop
		System.out.println("\nMultiplication table of 50 :");
		int j=1;
		while(j<=10) {
			System.out.println("50 x "+ j+"="+(50 * j));
			j++;
		}
		//using do while
		System.out.println("\nMultiplication table of 29:");
		int k=1;
		do {
			
			System.out.println("29 x " + k + " = " + (29 * k));
			k++;
		}while(k <= 10);

	}

}
