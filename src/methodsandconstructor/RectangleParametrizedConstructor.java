package methodsandconstructor;

public class RectangleParametrizedConstructor {
	
	float areaofRect;
	public RectangleParametrizedConstructor(int l, int b) {
		
		areaofRect=l*b;
		System.out.println("Areas="+areaofRect);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RectangleParametrizedConstructor obj=new RectangleParametrizedConstructor(2,6);

	}

}
