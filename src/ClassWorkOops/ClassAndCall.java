package ClassWorkOops;
class Parent {
    void parentMethod() {
        System.out.println("This is parent class");
    }
}
class Child extends Parent {
    void childMethod() {
        System.out.println("This is child class");
    }
}
public class ClassAndCall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent p = new Parent();
        p.parentMethod(); 
        System.out.println();
        Child c = new Child();
        c.childMethod();
        System.out.println();
        c.parentMethod(); 

	}

}
