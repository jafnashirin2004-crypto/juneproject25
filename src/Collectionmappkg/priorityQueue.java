package Collectionmappkg;

import java.util.Iterator;
import java.util.PriorityQueue;

public class priorityQueue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> ob=new PriorityQueue<String>();
		ob.add("Arya");
		ob.add("26");
		ob.add("Amaya");
		ob.add("25");
		
		Iterator itr=ob.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}

}
