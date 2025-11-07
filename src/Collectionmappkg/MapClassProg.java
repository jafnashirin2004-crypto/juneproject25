package Collectionmappkg;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class MapClassProg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeMap<Integer,String> ob=new TreeMap<Integer,String>();
		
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
