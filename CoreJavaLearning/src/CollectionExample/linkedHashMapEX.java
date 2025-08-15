package CollectionExample;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class linkedHashMapEX {

	
	//Linked Hash Map will maintain Insertion Order
	
	public void name() {
		LinkedHashMap<String, String> linkmap=new LinkedHashMap<String, String>();
		linkmap.put("Deadpool", "Ryan reynolds");
		linkmap.put("Wolverine", "Hugh Jackman");
		linkmap.put("Spiderman", "Tom Holland");
		linkmap.put("Batman", "RobertPattison");
		
		System.out.println(linkmap);
		
		HashMap<String, String> map2=new HashMap<String, String>();
		map2.put("Deadpool", "Ryan reynolds");
		map2.put("Wolverine", "Hugh Jackman");
		map2.put("Spiderman", "Tom Holland");
		map2.put("Batman", "RobertPattison");
		
		System.out.println(map2);
		
		
	}
	
	public static void main(String[] args) {
		linkedHashMapEX linkedHashMap=new linkedHashMapEX();
		linkedHashMap.name();

	}

}
