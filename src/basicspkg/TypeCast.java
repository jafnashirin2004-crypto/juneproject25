package basicspkg;

public class TypeCast {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char lett='M';
		int num=lett;
		float dec=num;
		System.out.println(lett+"\n"+dec);
		
		float dec1=num;
		int num2=(int)77;
		char let=(char)num2;
		System.out.println(num2+"\n"+dec1+"\n"+let);

	}

}
