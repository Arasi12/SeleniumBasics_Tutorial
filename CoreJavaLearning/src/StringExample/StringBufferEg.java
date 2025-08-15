package StringExample;

public class StringBufferEg {

	
	public static void main(String[] args) {
		System.out.println("String is IMMUTABLE");
		String name="Mohan";
		System.out.println("Appending a name to Original: "+name.concat("prasath"));
		System.out.println("Origninal Name: "+name);
		System.out.println("*******************");
		System.out.println("StringBuffer is MUTABLE");
		StringBuffer name1=new StringBuffer("Mohan");
		System.out.println("Appending a name to Original: "+name1.append("prasath"));
		System.out.println("Origninal Name: "+name1);
		
		//StringBuffer Methods
		//Reverse 
		System.out.println("Reversed name: "+ name1.reverse());
		//Replace
		StringBuffer replaceThis=new StringBuffer("mon");
		System.out.println(replaceThis.replace(0, 1, "drew"));
		//delete
		StringBuffer delete= new StringBuffer("xyzRiya");
		System.out.println(delete.delete(0, 3));
		//Insert
		StringBuffer insert=new StringBuffer("Moni");
		System.out.println(insert.insert(1,"sha"));
		//capacity
		System.out.println(insert.capacity());
		//Like String we have charAt, Substring, length methods as well
		
	}
	
}
