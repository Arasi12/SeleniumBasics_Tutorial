package staticKeyword;

public class class1 {
//Static method example
	 
	
	public static void name1() {		
		System.out.println("Im method 1");		
	}
	
	
	public void name2() {
		name1();
		System.out.println("Im method 2");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		name1();
		class1 class1=new class1();
		class1.name2();
	}

}
