package oopspkg;

class Computer{
	String brand;
	public void process() {
		System.out.println("Computer processing...");
	}
	
}
class Laptop extends Computer{
	String type="Gaming Laptop";
	public void portable() {
		System.out.println("Laptop is portable...");
	}
}

public class SingleInheritanceWork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Laptop ob=new Laptop();
		ob.brand="Lenova";
		System.out.println("Type:"+(ob.type));
		System.out.println("Brand:"+(ob.brand));
		ob.process();
		ob.portable();
		

	}

}
