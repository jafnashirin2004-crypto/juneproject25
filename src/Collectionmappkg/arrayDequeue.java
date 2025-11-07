package Collectionmappkg;

import java.util.ArrayDeque;

public class arrayDequeue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayDeque<String> ob=new ArrayDeque<String>();
		
		ob.add("Aryanandha");
		ob.add("26");
		ob.add("Amaya");
		ob.add("25");
		System.out.println(ob);
		
		ob.poll();
		System.out.println(ob);
		
		ob.addFirst("Ammu");
		ob.addLast("Appu");
		System.out.println(ob);
		
		System.out.println("Top element : "+ob.peek());
		System.out.println("First element : "+ob.peekFirst());
		System.out.println("Last element : "+ob.peekLast());
		
		System.out.println("Deleted element : "+ob.pollFirst());
		System.out.println(ob);
		
		ob.pollLast();
		System.out.println(ob);
	}

}
