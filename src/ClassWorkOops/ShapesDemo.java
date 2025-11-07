package ClassWorkOops;
class Shapes {
    void area() {
        System.out.println("Area method of Shape");
    }
}
class Triangle extends Shapes {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    void area() {
        double area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }
}
class Circle extends Shapes {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void area() {
        double area = 3.1416 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}
class Rectangle extends Shapes {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    void area() {
        double area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }
}
public class ShapesDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shapes shape;

        shape = new Triangle(10, 5);
        shape.area();

        shape = new Circle(7);
        shape.area();

        shape = new Rectangle(8, 4);
        shape.area();

	}

}
