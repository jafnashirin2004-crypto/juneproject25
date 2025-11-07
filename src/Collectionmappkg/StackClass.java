package Collectionmappkg;

import java.util.Stack;

public class StackClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack li=new Stack();
		
		//inserting elements
		li.push("Nadha");
		li.push("Abhina");
		li.push("Nisnaya");
		li.push("Geethu");
		
		System.out.println(li);
		
		li.push(19);
		li.push(3);
		
		for(int i=0; i<li.size(); i++) {
			System.out.println(li.get(i));
		}
		//remove top elemeents
		li.pop();
		System.out.println(li);
		
		System.out.println("Top element :"+(li.peek()));

	}

}
