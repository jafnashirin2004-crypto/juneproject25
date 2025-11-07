package basicspkg;

public class InstAndStat {
	String name;
	String Age;
	String Email;
	static String course="Testing";
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InstAndStat student1=new InstAndStat();
		System.out.println("Student Name:"+(student1.name="jafna"));
		System.out.println("Student age:"+(student1.Age="21"));
		System.out.println("Student Email:"+(student1.Email="jafna123@gmail.com"));
		System.out.println("Course:"+course);
		System.out.println("---------------------------------");
		
		
		InstAndStat student2=new InstAndStat();
		System.out.println("Student Name:"+(student2.name="nisnaya"));
		System.out.println("Student age:"+(student2.Age="21"));
		System.out.println("Student Email:"+(student2.Email="nisnaya123@gmail.com"));
		System.out.println("Course:"+(course="developer"));
		System.out.println("---------------------------------");
		
		InstAndStat student3=new InstAndStat();
		System.out.println("Student Name:"+(student3.name="maya"));
		System.out.println("Student age:"+(student3.Age="22"));
		System.out.println("Student Email:"+(student3.Email="maya123@gmail.com"));
		System.out.println("Course:"+(course="python"));
		System.out.println("---------------------------------");

	}

}
