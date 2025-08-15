package CollectionExample;

import java.nio.channels.NonReadableChannelException;
import java.util.TreeMap;

public class treemapEx {

	public void name() {
		TreeMap<String, String> treeMap=new TreeMap<String, String>();
		
		//Null Insertion is not possible in TreeMap, it will throw nullpointerexception
		
		//TreeMap will maintain default Ascending Order
		treeMap.put("Deadpool", "Ryan reynolds");
		treeMap.put("Wolverine", "Hugh Jackman");
		treeMap.put("Batman", "RobertPattison");
		//Duplicate Key will lead to overwrite the value
		treeMap.put("Spiderman", "Andrew Garfield");
		treeMap.put("Spiderman", "Tom Holland");
		treeMap.put("A", "VAl");
		System.out.println(treeMap);
		
	}
	
	
	public static void main(String[] args) {
		treemapEx treemapEx=new treemapEx();
		treemapEx.name();
	}

}
