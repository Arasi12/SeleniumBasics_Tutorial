package CollectionExample;

import java.util.ArrayList;
import java.util.List;

public class ArraylistExample {

	
	
	public void name() {
		List<String> arraylist1=new ArrayList<String>();
		arraylist1.add("Ferrari");
		arraylist1.add("Ford");
		arraylist1.add("Ford");
		arraylist1.add("RangeRover");
		arraylist1.add("Bugati");
		
		System.out.println(arraylist1);
		
		System.out.println(arraylist1.get(4));
		System.out.println(arraylist1.indexOf("Rangerover"));
	}
	
	
	
	public static void main(String[] args) {
		ArraylistExample arraylistExample=new ArraylistExample();
		arraylistExample.name();
	}

}
