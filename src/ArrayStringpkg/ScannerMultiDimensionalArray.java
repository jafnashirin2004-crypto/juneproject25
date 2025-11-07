package ArrayStringpkg;

import java.util.Scanner;

public class ScannerMultiDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int r,c;
		System.out.println("Enter row size:");
		r=scan.nextInt();
		System.out.println("Enter Column size:");
		c=scan.nextInt();
		int a[][]=new int[r][c];
		
		System.out.println("Enter array elements:");
		for(int i=0; i<r; i++) {
			for(int j=0; j<c; j++) {
				a[i][j]=scan.nextInt();
			}
		}
		System.out.println("Elements are : ");
		for(int i=0; i<r; i++) {
			for(int j=0; j<c; j++) {
				System.out.print(a[i][j]+"");
			}
			System.out.println();
		}

	}

}
