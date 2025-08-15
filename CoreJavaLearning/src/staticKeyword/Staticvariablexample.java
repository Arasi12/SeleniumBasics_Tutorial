package staticKeyword;

public class Staticvariablexample {

	
	 String nameString;
	static int amount;
	
	
	
	public static void main(String[] args) {
		Staticvariablexample object1= new Staticvariablexample();
		System.out.println(object1.amount);
		System.out.println(object1.nameString);
		
		object1.amount=1000;
		object1.nameString="Arasi";
		
		Staticvariablexample object2= new Staticvariablexample();
		object2.nameString="Mohan";
		object2.amount=9999;
		
		System.out.println(object1.amount);
		System.out.println(object1.nameString);
		
		System.out.println(object2.amount);
		System.out.println(object2.nameString);
	}

}
