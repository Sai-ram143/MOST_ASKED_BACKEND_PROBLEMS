package Map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo4 {

	public static void main(String[] args) {
		Map<Integer,String> map = new HashMap<>(); 
		map.put(1, "C");
		map.put(2, "C++");
		map.put(3, "Java");
		map.put(4, ".net");
	
		map.forEach((k,v)->System.out.println("Key :"+k+" Value :"+v) );           
		           
		System.out.println("Return Old Object value :"+map.put(4,"Python"));  

		Set keys =  map.keySet();
		System.out.println("All keys are :"+keys);

		Collection values = map.values();
		System.out.println("All values are :"+values);
	
		for(Map.Entry m : map.entrySet())
		 {  
			 System.out.println(m.getKey()+" = "+m.getValue());  
		}  

	}

}
