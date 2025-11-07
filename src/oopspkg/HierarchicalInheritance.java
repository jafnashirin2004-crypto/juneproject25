package oopspkg;
class P_Vehicles{
	String company;
	public void fuel() {
		System.out.println("petrol");
		
	}
}
class c_Car extends P_Vehicles{
	String color="Red";
	public void speed() {
		System.out.println("Minimum 120");
	}
}
class c_Bike extends P_Vehicles{
	int price=50000;
	public void start() {
		System.out.println("key start");
	}
}
public class HierarchicalInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		c_Car c=new c_Car();
		System.out.println("color="+(c.color));
		System.out.println("company="+(c.company="i10"));
		c.fuel();
		c.speed();
		
		c_Bike b=new c_Bike();
		System.out.println("company="+(b.company="honda"));
		System.out.println("price="+(b.price));
		b.fuel();
		b.start();

	}

}
