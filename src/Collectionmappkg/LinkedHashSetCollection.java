package Collectionmappkg;

import java.util.LinkedHashSet;

public class LinkedHashSetCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedHashSet<String> ob=new LinkedHashSet<String>();
		
		ob.add("Nadha");
		ob.add("Adhithya");
		ob.add("Majidha");
		ob.add("Geethu");
		
		for(String data: ob) {
			System.out.println(data);
		}
		ob.add("Geethu");

	}

}
