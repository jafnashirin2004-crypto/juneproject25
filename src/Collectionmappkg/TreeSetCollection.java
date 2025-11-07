package Collectionmappkg;

import java.util.TreeSet;

public class TreeSetCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeSet<String> ob=new TreeSet<String>();
		
		ob.add("Nadha");
		ob.add("Adhithya");
		ob.add("Majidha");
		ob.add("Geethu");
		
		for(String data:ob) {
			System.out.println(data);
		}

	}

}
