package ArrayStringpkg;

public class Bytes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//getBytes
		String S="JAFNA SHIRIN";
		byte b[]=S.getBytes();
		for(int i=0; i < S.length(); i++) {
			System.out.println(b[i]);
		}
		
		//substring
		System.out.println(S.substring(3));
		System.out.println(S.substring(0,4));
		
		//string startswith
		String s="Luminar technolab is good";
		System.out.println(s.startsWith("Lum"));
		System.out.println(s.startsWith("technolab"));
		System.out.println(s.startsWith("good"));
		System.out.println(s.startsWith("was"));
		
		//string endswith
		String s0="india is my country";
		System.out.println(s0.endsWith("my"));
		System.out.println(s0.endsWith("country"));
		System.out.println(s0.endsWith("try"));
		
		//string replace
		String S6="software testing";
		System.out.println(S6.replace('t','a'));
		
		
		
		// trim
		String s1="hello java             ";
		//System.out.println(s+"programming language");
		System.out.println(s1.trim()+" programming language");
		
		
		
				
	

	}

}
