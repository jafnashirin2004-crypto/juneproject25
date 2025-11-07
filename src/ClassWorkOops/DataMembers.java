package ClassWorkOops;
class Member {
    String name;
    int age;
    String phoneNumber;
    String address;
    double salary;
    void printSalary() {
        System.out.println("Salary: $" + salary);
    }
}
class Employee extends Member {
    String specialization;
}
class Manager extends Member {
    String department;
}
public class DataMembers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp = new Employee();
        emp.name = "Jafna";
        emp.age = 28;
        emp.phoneNumber = "9876543210";
        emp.address = "123 Luminart";
        emp.salary = 50000;
        emp.specialization = "Software Tester";
       
        Manager mgr = new Manager();
        mgr.name = "Nisnaya";
        mgr.age = 35;
        mgr.phoneNumber = "9123456780";
        mgr.address = "Luminar Technolab";
        mgr.salary = 10000;
        mgr.department = "IT Department";
        
        System.out.println("Employee Details:");
        System.out.println("Name: " + emp.name);
        System.out.println("Age: " + emp.age);
        System.out.println("Phone Number: " + emp.phoneNumber);
        System.out.println("Address: " + emp.address);
        System.out.println("Specialization: " + emp.specialization);
        emp.printSalary();
        System.out.println();
       
        System.out.println("Manager Details:");
        System.out.println("Name: " + mgr.name);
        System.out.println("Age: " + mgr.age);
        System.out.println("Phone Number: " + mgr.phoneNumber);
        System.out.println("Address: " + mgr.address);
        System.out.println("Department: " + mgr.department);
        mgr.printSalary();

	}

}
