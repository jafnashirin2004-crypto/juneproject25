package oopspkg;

public class MethodOverlodingPoly {
	public void add() {
		int a,b,s;
		a=10; b=39;
		s=a+b;
		System.out.println(s);	
		}
	public int add(int a,int b,int c) {
		int sum=a+b+c;
		return sum;
	}
	public void add(int x, int y, float z) {
		float sum=x+y+z;
		System.out.println("Sum"+sum);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverlodingPoly ob=new MethodOverlodingPoly();
		System.out.println(ob.add(1, 100, 60));
		ob.add();
		ob.add(10, 60, 85.05f);

	}

}
