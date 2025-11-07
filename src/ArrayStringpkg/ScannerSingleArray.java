package ArrayStringpkg;

import java.util.Scanner;

public class ScannerSingleArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int size;
		System.out.println("enter array size:");
		size=scan.nextInt();
		int a[]=new int[size];
		
		System.out.println("enter array elements:");
		for(int i=0; i<size; i++) {
			a[i]=scan.nextInt();
		}
		for(int data : a) {
			System.out.println(data);
		}

	}

}
