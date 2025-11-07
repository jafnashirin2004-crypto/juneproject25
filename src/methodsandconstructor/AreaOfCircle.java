package methodsandconstructor;

public class AreaOfCircle {
	//function with no return type and no parameter
	public void areaofcircle() {
		float pi=3.144f,area;
		int r=4;
	    area=pi*r*r;
		System.out.println("Area of circle:"+area);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AreaOfCircle obj=new AreaOfCircle();
		obj.areaofcircle();
		
		

	}

}
