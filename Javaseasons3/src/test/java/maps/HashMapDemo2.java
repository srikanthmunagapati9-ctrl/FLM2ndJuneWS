package maps;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapDemo2 {

	public static void main(String[] args) {
		
		HashMap<String, String> hmap=new HashMap<String, String>();
		hmap.put("Manager", "sri");
		hmap.put("Tester", "Gopal");
		hmap.put("Developer", "Rahul");
		hmap.put("BA", "Soban");
		
		Set<Entry<String, String>> entries=hmap.entrySet();
		
		for(Entry<String, String> temp: entries) {
			
			
			System.out.println(temp.getKey()+"---"+temp.getValue());
		}
		
	}

}
