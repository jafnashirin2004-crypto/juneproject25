package Operators;

public class LogicalOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10,b=20;
		boolean res=a>b;
		boolean res1=a!=b;
		
		System.out.println(res+"\n"+res1);
		
		System.out.println(!res); //Logical Not "!"
		
		System.out.println(res&&res1); //Logical And "&"
		
		System.out.println(res||res1); //Logical Or "||"
		
		

	}

}
