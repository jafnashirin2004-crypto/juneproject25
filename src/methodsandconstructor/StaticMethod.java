package methodsandconstructor;

public class StaticMethod {
	//static method
	public static void display() {
		System.out.println("Hellow.....");
		
	}
	//instance method
	public void print() {
		System.out.println("Hai");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		display();//static method
		
		StaticMethod obj=new StaticMethod();//instance method
		obj.print();

	}

}
