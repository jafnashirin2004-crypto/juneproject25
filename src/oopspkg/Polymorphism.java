package oopspkg;
class ParentBirds{
	public void haslegs() {
		System.out.println("2 legs");
	}
	public void haslegs(int noOflegs) {
		System.out.println("Number of legs is"+noOflegs);
	}
	public void sounds() {
		System.out.println("tweet..........tweet");
	}
	
}
class C_Crow extends ParentBirds{
	public void sounds() {
		System.out.println("kaaa...............kaaa");
	}
}

public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C_Crow c=new C_Crow();
		c.haslegs(2);
		c.sounds();

	}

}
