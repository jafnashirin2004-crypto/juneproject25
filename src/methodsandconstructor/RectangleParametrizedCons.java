package methodsandconstructor;

public class RectangleParametrizedCons {
	
	float areaofRect;
	public RectangleParametrizedCons(int l,int b) {
		areaofRect=l*b;
	}
	public void display() {
		System.out.println("Area="+areaofRect);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RectangleParametrizedCons obj=new RectangleParametrizedCons(2,6);
		obj.display();
		
		//copy constructor
		RectangleParametrizedCons obj1=obj;
		obj1.display();

	}

}
