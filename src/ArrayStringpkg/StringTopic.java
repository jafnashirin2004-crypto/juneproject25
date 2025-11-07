package ArrayStringpkg;

public class StringTopic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//char array
		char a[]= {'H','e','l','l','o'};
		System.out.println(a);
		
		//String array
		String name[]= {"Jafna","Nisnaya","Geethu","seethal"};
		System.out.println(name[3]);
		for(int i=0; i<name.length; i++) {
			System.out.println(name[i]);
		}
		//string literals
		String fname="Anu";
		String lname="tom";
		
		System.out.println(fname+lname);
		
		String s="Lum";
		String s1="Lum";
		
		System.out.println(s==s1);
		
		//new keyword-heap
		String s2=new String("Lum");
		String s3=new String("Lum");
		
		System.out.println(s2==s3);
		System.out.println(s2.equals(s3));
		
		//String immutable
		String value="Luminar";
		value.concat("opens in calicut");
		System.out.println(value);
		
		//stringBuffer and Builder-mutable
		StringBuilder name1=new StringBuilder("Anjana");
		StringBuilder name2=new StringBuilder("Nair");
		name1.append(name2);
		System.out.println(name1);
		name1.append("House");
		System.out.println(name1);
		
		
		
				

	}

}
