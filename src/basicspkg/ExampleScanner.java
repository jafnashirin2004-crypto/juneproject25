package basicspkg;

import java.util.Scanner;

public class ExampleScanner {

	public static void main(String[] args) {
	// TODO Auto-generated method stub
		String name;
		int id;
		float mark;
		
		Scanner var=new Scanner(System.in);
		System.out.println("Enter your name");
		name=var.nextLine();
		
		System.out.println("Enter your id");
		id=var.nextInt();
		
		System.out.println("Enter your mark");
		mark=var.nextFloat();
		
		System.out.println(name);
		System.out.println(id);
		System.out.println(mark);

	}

}
