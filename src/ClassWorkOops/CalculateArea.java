package ClassWorkOops;
class Shape {
	double calculateArea() {
        return 0;
    }
}
class Circles extends Shape {
    double radius;

    Circles(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return 3.1416 * radius * radius;
    }
}
class Rectangles extends Shape {
    double length, width;

    Rectangles(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double calculateArea() {
        return length * width;
    }
}
class Triangles extends Shape {
    double base, height;

    Triangles(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}
public class CalculateArea {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape s;

        s = new Circles(7);
        System.out.println("Area of Circle: " + s.calculateArea());

        s = new Rectangles(8, 4);
        System.out.println("Area of Rectangle: " + s.calculateArea());

        s = new Triangles(10, 5);
        System.out.println("Area of Triangle: " + s.calculateArea());

	}

}
