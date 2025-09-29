package maps;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapDemo3 {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hmap=new HashMap<Integer, String>();
		hmap.put(100, "sri");
		hmap.put(101, "Gopal");
		hmap.put(102, "Rahul");
		hmap.put(103, "Soban");
		
		Set<Entry<Integer, String>> entries=hmap.entrySet();
		
		for(Entry<Integer, String> temp: entries) {
			
			
			System.out.println(temp.getKey()+"---"+temp.getValue());
		}
		
	}

}
