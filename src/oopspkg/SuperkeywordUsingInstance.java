package oopspkg;
class ParentVehicle{
	int speed=120;
}

class childBike extends ParentVehicle{
	int speed=60;
	public void display() {
		System.out.println(super.speed);
		System.out.println(speed);
	}
}

public class SuperkeywordUsingInstance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		childBike ob=new childBike();
		ob.display();

	}

}
