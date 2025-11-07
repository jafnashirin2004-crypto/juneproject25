package ClassWorkMethodsAndConstructor;
class Student {
    String name;
    int age;

    // Parameterized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor
    Student(Student s) {
        this.name = s.name;
        this.age = s.age;
    }

    // display student details
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
public class CopyObjectExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Student s1 = new Student("Alice", 20);
	        System.out.println("Original Object:");
	        s1.display();

	        // Copying object using copy constructor
	        Student s2 = new Student(s1);
	        System.out.println("Copied Object:");
	        s2.display();

	}

}
