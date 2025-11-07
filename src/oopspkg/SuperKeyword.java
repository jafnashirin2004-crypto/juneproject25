package oopspkg;
class ParentVehicles{
//	
	public void start() {
		System.out.println("Key start");
	}
}
class ChildBike extends ParentVehicles{
	public void start() {
		super.start();
		System.out.println("Kick Start");
	}
}

public class SuperKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildBike c=new ChildBike();
		c.start();

	}

}
