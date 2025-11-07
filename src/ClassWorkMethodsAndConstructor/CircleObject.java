package ClassWorkMethodsAndConstructor;
class Circle {
    double radius;

    // Constructor
    Circle(double r) {
        radius = r;
    }

     double getArea() {
        return 3.1416 * radius * radius;
    }

    
    void display() {
        System.out.println("Radius: " + radius + ", Area: " + getArea());
    }
}


public class CircleObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle c1 = new Circle(2.0);
        Circle c2 = new Circle(12.0);
        Circle c3 = new Circle(24.0);

        
        System.out.println("Circle Details:");
        c1.display();
        c2.display();
        c3.display();


	}

}
