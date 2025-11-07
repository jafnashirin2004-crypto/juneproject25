package oopspkg;

class p_Animals{
	String color;
	
	public void eat() {
		System.out.println("Animal eating..");
	}
}
class c_Dog extends p_Animals{
	String breed="pug";
	
	public void Sound() {
		System.out.println("Barking...");
	}
	
}

public class SingleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		c_Dog ob=new c_Dog();
		System.out.println("Breed : "+(ob.breed));
		System.out.println("colour : "+(ob.color="black"));
		ob.Sound();

	}

}
