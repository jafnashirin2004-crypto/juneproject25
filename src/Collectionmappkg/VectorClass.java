package Collectionmappkg;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;

public class VectorClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List li1=new Vector();
		
		li1.add("Chaitra");
		li1.add(10);
		li1.add("java");
		li1.add("Arya");
		li1.add(20);
		li1.add(10);
		

		System.out.println(li1);
		
		//display random values
		System.out.println(li1.get(3));
		
		//sequentially
		//for each
	//	System.out.println("Datas are : ");
		//for(int data:li1) {
			//System.out.println(data);
		//}
		li1.add(70);
		li1.add(200);
		
		//using simple for loop
		for(int i=0;i<li1.size();i++) {
			System.out.println(li1.get(i));
		}
		//remove elements
	    li1.remove(4);
	    System.out.println(li1);
	    
	    //using while loop
	    Iterator itr=li1.iterator();
	    while(itr.hasNext()) {
	    	System.out.println(itr.next());
	    }
	    
	    }
	 
	}


