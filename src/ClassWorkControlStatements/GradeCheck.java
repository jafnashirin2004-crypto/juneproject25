package ClassWorkControlStatements;

public class GradeCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int mark=85;
		if(mark > 90) {
			System.out.println("Grade: A");
		}
		else if(mark >=70 && mark <= 89) {
			System.out.println("Grade: B");
		}
		else if(mark >=50 && mark <= 69) {
			System.out.println("Grade: C");
		}
		else {
			System.out.println("Grade: D");
		}

	}

}
