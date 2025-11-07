package methodsandconstructor;

import java.util.Scanner;

public class AreaScannerWork {
	public double area(double r) {
		double pi=3.14159;
		double a=pi*r*r;
		return a;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AreaScannerWork obj=new AreaScannerWork();
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter radius of circle");
		double radius=scan.nextDouble();
		double result=obj.area(radius);
		System.out.println("Area of circle="+result);

	}

}
