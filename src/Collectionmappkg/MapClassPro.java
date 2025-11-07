package Collectionmappkg;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapClassPro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<Integer,String> ob=new HashMap<Integer,String>();
		
		ob.put(1, "Anu");
		ob.put(10, "Manu");
		ob.put(3, "Java");
		ob.put(6, "Arun");
		ob.put(15, "Riya");
		
		System.out.println(ob);
		
		System.out.println(ob.get(3));
		
		Set mapset=ob.entrySet();
		
		Iterator itr=mapset.iterator();
		while(itr.hasNext()) {
			
			Map.Entry entry=(Map.Entry) itr.next();//type casting
			System.out.println(entry.getKey()+" "+entry.getValue());
		}

	}

}
