package Operators;

public class TernaryOperationWork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1=20,n2=10,number=-15;
		int res=(n1>n2)?(n1+n2):(n1-n2);
		System.out.println("Result:"+res);
		
		String result=(number>0)?"positive number":"negative number";
		System.out.println("result:"+result);

	}

}
