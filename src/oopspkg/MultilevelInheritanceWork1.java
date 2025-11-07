package oopspkg;
class Vehicles{
	String company;
	public void Start() {
		System.out.println("Starting to....");
	}
}
class Car extends Vehicles{
	String name="Breza";
	public void seat() {
		System.out.println("5 seats are available..");
	}
}
class maruthi extends Car{
	String fuel="Diesel";
	public void speed() {
		System.out.println("maximum speed is=240");
	}
	
}

public class MultilevelInheritanceWork1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		maruthi obj=new maruthi();
		System.out.println("company="+(obj.company="honda"));
		System.out.println("name="+(obj.name));
		System.out.println("fuel="+(obj.fuel));
		obj.seat();
		obj.speed();
		obj.Start();

	}

}
