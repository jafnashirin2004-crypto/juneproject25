package oopspkg;
class parentvehicle{
	public parentvehicle(String start) {
		System.out.println(start);
	}
}
class Childbike extends parentvehicle{
	public Childbike() {
		super("key start in vehicle");
		System.out.println("kick start");
	}
}
public class SuperKeywordUsingCons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Childbike obj=new Childbike();

	}

}
