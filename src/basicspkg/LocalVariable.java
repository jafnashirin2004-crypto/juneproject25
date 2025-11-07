package basicspkg;

public class LocalVariable {
	public void add(){
		int num1,num2,sum;
		num1=40;
		num2=20;
		sum=num1+num2;
		System.out.println("Sum of numbers:"+sum);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalVariable obj=new LocalVariable();
		obj.add();

	}

}
