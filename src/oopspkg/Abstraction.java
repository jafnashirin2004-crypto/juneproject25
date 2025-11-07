package oopspkg;

abstract class PVehicles{
	abstract public void starts();
	public void speed() {
		System.out.println("120");
	}
}
class cbike extends PVehicles{
	public void starts() {
		System.out.println("kick start");
	}
	
}
class ccars extends PVehicles{
	public void starts() {
		System.out.println("self start");
	}
}
public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ccars ob=new ccars();
		ob.speed();
		ob.starts();

	}

}
