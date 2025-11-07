package Collectionmappkg;

import java.util.HashSet;

public class HashSetCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<String> ob=new HashSet<String>();
		
		ob.add("Nadha");
		ob.add("Adhitya");
		ob.add("Majidha");
		ob.add("Geethu");
		
		for(String data:ob) {
			System.out.println(data);
		}
		

	}

}
