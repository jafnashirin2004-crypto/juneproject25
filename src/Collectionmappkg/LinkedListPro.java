package Collectionmappkg;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListPro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> li=new LinkedList<Integer>();
		LinkedList<Integer> li1=new LinkedList<Integer>();
		
		li.add(10);
		li.add(20);
		li.add(100);
		li.add(39);
		
		System.out.println(li);
		
		//display random values
		System.out.println(li.get(3));
		
		//sequentially
		//for each
		System.out.println("Datas are : ");
		for(int data:li) {
			System.out.println(data);
		}
		li.add(70);
		li.add(200);
		
		//using simple for loop
		for(int i=0;i<li.size();i++) {
			System.out.println(li.get(i));
		}
		//remove elements
	    li.remove(4);
	    System.out.println(li);
	    
	    //using while loop
	    Iterator itr=li.iterator();
	    while(itr.hasNext()) {
	    	System.out.println(itr.next());
	    }
	    
	    //add all datas
	    li.addAll(li);
	    System.out.println(li1);

	}

}
