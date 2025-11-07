package ControlStatements;

public class ForLoopWork3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		int x=0,y=1,z;
		System.out.println("fibonacci series");
		for(int i=1; i<=n; i++) {
			System.out.print(x+" "); {
				z=x+y;
				x=y;
				y=z;
			}
		}

	}

}
