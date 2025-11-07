package ClassWorkOops;
class Person {
	private String name;
    private int age;
    private String country;
public String getName() {
    return name;
}
public void setName(String name) {
    this.name = name;
}
public int getAge() {
    return age;
}
public void setAge(int age) {
    if (age > 0) {
        this.age = age;
    } else {
        System.out.println("Invalid age!");
    }
}
public String getCountry() {
    return country;
}
public void setCountry(String country) {
    this.country = country;
}
public void display() {
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Country: " + country);
}
}
public class PersonDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p = new Person();
		p.setName("Alice");
        p.setAge(25);
        p.setCountry("USA");
        System.out.println("Person Details:");
        p.display();

	}

}
