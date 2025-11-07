package Operators;

public class UnaryOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//unary(-)
		int N1=10;
		N1=-N1;
		System.out.println(N1);
		
		//Not operator(!)
		boolean N2;
		N2=!true;
		System.out.println(N2);
		
		//increment operator(++)
		//1.pre-increment
		int num=5;
		++num;
		System.out.println(num);
		
		//2.post-increment
		int num1=5;
		num++;
		System.out.println(num1);
		
		//decrement operator(--)
		//1.post-decrement
		int num2=9;
		num2--;
		System.out.println(num2);
		
		//2.pre-decrement
		int num3=9;
		--num3;
		System.out.println(num3);
		
		//bitwise complement[~N=-(N+1)]
		int a=8,result;
		result=~a;	
	    System.out.println("result");
		
		
		

	}

}
