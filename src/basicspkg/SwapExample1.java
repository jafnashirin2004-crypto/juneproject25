package basicspkg;

public class SwapExample1 {
	public static void main(String[] args) {
		int num1,num2,num3;
		num1=10;
		num2=20;
		System.out.println(num1+"\t"+num2);
		
		num3=num1;
		num1=num3;
		num2=num3;
		System.out.println(num1+"\t"+num2);
	}

}
