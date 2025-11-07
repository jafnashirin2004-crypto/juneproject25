package oopspkg;
class P_Birds{
	public void sound() {
		System.out.println("Tweet...............Tweet");
	}
	
}
class c_Duck extends P_Birds{
	public void sound() {
		System.out.println("Quack.................Quack");
	}
}
public class MethodOverridingPoly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//P_Birds d=new c_Duck();//dynamic binding
		c_Duck d=new c_Duck();
		d.sound();

	}

}
