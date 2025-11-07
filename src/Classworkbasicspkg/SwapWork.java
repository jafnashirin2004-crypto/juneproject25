package Classworkbasicspkg;

public class SwapWork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int m = 9, n = 5;
		//swapping using third variable
		int temp = m;
		n = temp;
		System.out.println("Using third variable: m= " + m + " ,n = " + n);
		
		m = 9;
		n = 5;
		//swapping without using third variable
		m = m + n;
		n = m - n;
		m = m - n;
		System.out.println("without third variable: m = " + m + " , n = " + n);

	}

}
