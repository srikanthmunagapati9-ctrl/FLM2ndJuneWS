package maps;

import java.util.Collection;
import java.util.HashMap;

public class HashMapDemo1 {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hmap=new HashMap<Integer, String>();
		hmap.put(100, "sri");
		hmap.put(101, "Gopal");
		hmap.put(102, "Rahul");
		hmap.put(103, "Soban");
		
		 String obj=hmap.get(100);
		 
		Collection<String> obj1= hmap.values();
		
		System.out.println("Sri".hashCode());
		
		System.out.println(hmap);
		
		System.out.println(obj);
		
		System.out.println(obj1);
		
		
		
	}

}
