package ClassWorkOops;
class Students {
    String name;
    int roll_no;

      Students(String n, int r) {
        name = n;
        roll_no = r;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + roll_no);
    }
}
public class StudentObjectDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students s1 = new Students("John", 2);
		s1.display();

	}

}
