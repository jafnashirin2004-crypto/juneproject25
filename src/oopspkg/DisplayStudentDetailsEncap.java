package oopspkg;

public class DisplayStudentDetailsEncap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudentPageEncap stud=new StudentPageEncap();
		stud.setName("Jafna");
		stud.setRegid(32);
		
		System.out.println(stud.getName());
		System.out.println(stud.getRegid());

	}

}
