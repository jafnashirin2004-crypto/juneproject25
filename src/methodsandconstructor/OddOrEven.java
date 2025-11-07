package methodsandconstructor;

public class OddOrEven {
	//function with return type and no parameter
	public String oddEven() {
		int num=10;
		String exp=(num%2==0)?"Even":"Odd";
		return exp;
	}
		
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OddOrEven oe=new OddOrEven();
		//System.out.println("Answer="+(oe.oddEven()));
		String newexp=oe.oddEven();
		System.out.println(newexp);
		
		

	}

}
