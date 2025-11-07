package ArrayStringpkg;

public class StringTask1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//string length
		String s="Jafna shirin";
	    System.out.println(s.length());
	    
	    //string charAt
	    String s1="Shirin";
	    char c=s1.charAt(3);
	    System.out.println(c);
	    
	    //string compareTo
	    String s2="hello";
	    String s3="hello";
	    String s4="world";
	    String s5="hemlo";
	    String s6="flag";
	    System.out.println(s2.compareTo(s3));
	    System.out.println(s2.compareTo(s4));
	    System.out.println(s2.compareTo(s5));
	    System.out.println(s2.compareTo(s6));
	    
	    //string Concat
	    String S1="Luminar";
	    String S2="Technolab";
	    System.out.println(S1.concat(S2));
	    
	    //String contains
	    String S="Java is a high level programming language";
	    System.out.println(S.contains("high level"));
	    System.out.println(S.contains("Language"));
	    System.out.println(S.contains("machine level"));
	    
	    //string equals
	    String s0="good";
	    String s7="good";
	    String s8="Good";
	    String s9="hello";
	    System.out.println(s0.equals(s7));
	    System.out.println(s7.equals(s8));
	    System.out.println(s8.equals(s9));
	    
	    //string toLowercase
	    String S4="JAFNA";
	    System.out.println(S4.toLowerCase());
	    
	    //string toUppercase
	    String S5="jafnashirin";
	    System.out.println(S5.toUpperCase());
	    
	    
	    
				
				

	}

}
