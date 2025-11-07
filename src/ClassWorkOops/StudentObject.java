package ClassWorkOops;
class Student {
    String name;
    int rollNumber;
    String phoneNumber;
    String address;

    Student(String name, int rollNumber, String phoneNumber, String address) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Address: " + address);
        System.out.println();
    }
}
public class StudentObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student("Sam", 101, "9876543210", "123 Elm Street");
        Student s2 = new Student("John", 102, "9123456780", "456 Oak Avenue");
        System.out.println("Student Details:");
        s1.display();
        s2.display();


	}

}
