package oopspkg;
class P_Animals{
	String color;
	public void eat() {
		System.out.println("Eating...");
	}
}
class Pc_Dog extends P_Animals{
	String breed="Pug";
	public void sound() {
		System.out.println("Bark....");
	}
	
}


public class Puppies extends Pc_Dog {
	int age=1;
	public void hobby() {
		System.out.println("playing...");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Puppies dog=new Puppies();
		System.out.println("Breed="+(dog.breed));
		System.out.println("Color="+(dog.color="grey"));
		System.out.println("Age="+(dog.age));
		
		dog.hobby();
		dog.sound();
		dog.eat();

	}

}
