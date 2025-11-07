package methodsandconstructor;

public class RectangleConstructot {
	//instance variable
	int length,breadth;
	float areaofRect;
	
	//Default constructor
	public RectangleConstructot() {
		length=10;
		breadth=3;
		areaofRect=length*breadth;
		System.out.println("Area of Rectangle="+areaofRect);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RectangleConstructot obj=new RectangleConstructot();

	}

}
