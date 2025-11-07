package Operators;

public class ArithmeticOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int A,B,mod,val,x,z,y,equa,exp;
		float num,c,div;
		A=20;
		B=10;
		num=20;
		c=40;
		val=4/2+8*4-(5+2)%3;
		x=2;
		y=8;
		z=4;
		equa=x+z/x+(z%y)*(z-x);
		exp=z/x+y*x-(y+x)%z;
				
		mod=A%B;
		div=num/c;
		System.out.println("Mod="+mod+"\n"+"Div="+div+"\n"+"Val="+val+"\n"+"Result="+equa+"\n"+"Express="+exp);
		
		
		
				

	}

}
