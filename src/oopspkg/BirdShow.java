package oopspkg;

public class BirdShow implements ParenBirdsInterface{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ParenBirdsInterface ob=new BirdShow();//upcasting
		ob.display();
		ob.sound();

	}

	@Override
	public void sound() {
		// TODO Auto-generated method stub
		System.out.println("Tweet..............Tweet");
		
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Birds");
		
	}

}
