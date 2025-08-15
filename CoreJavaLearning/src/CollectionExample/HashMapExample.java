package CollectionExample;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {

	
	public void name() {
		
		HashMap<Integer, String> employeemap=new HashMap<Integer, String>();
		employeemap.put(1, "Arasi");
		employeemap.put(2, "Mohan");
		employeemap.put(3, "Appa");
		employeemap.put(4, "Amma");
		
		System.out.println(employeemap);
		
		//Retrive a value
		System.out.println("Retrieve");
		System.out.println(employeemap.get(3));
		
		//To take a copy of existing map
		HashMap<Integer,String> map2=new HashMap<Integer, String>();
		map2.putAll(employeemap);
		System.out.println(map2);
		
		//Another Way - clone a Map
		HashMap<Integer,String> map3=new HashMap<Integer, String>();
		System.out.println("Cloned Map:  "+employeemap.clone());
		
		//delete Map contents
		map2.clear();
		System.out.println(map2);
		
		//To check if key is present in map or not
		System.out.println(employeemap.containsKey(2));
		
		//To check if value is present in map or not
		System.out.println(employeemap.containsValue("Amma"));
		
		//IsEmpty
		System.out.println(employeemap.isEmpty());
		
		//Fetch the Set of keys in the Map
		System.out.println("Key Set : "+employeemap.keySet());
		

		//Fetch the Set of keys in the Map
		System.out.println("Values : "+employeemap.values());
		
		//Entry Set
		System.out.println("Entry Set :"+employeemap.entrySet() );
	}
	
	public static void main(String[] args) {
		HashMapExample mapExample=new HashMapExample();
		mapExample.name();
	}

}
