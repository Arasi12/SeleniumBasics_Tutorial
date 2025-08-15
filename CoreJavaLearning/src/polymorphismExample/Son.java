package polymorphismExample;

public class Son extends Parents {

	@Override
	public void marriage() {
		System.out.println("But My marriage My rules");
	}
	
	
	public static void main(String[] args) {
		Parents parents=new Son(); //Parentclass ref =new childclass();
		
		parents.properties();		
		
		//parents.marriage();
		//When a child class is not satisfied with the implementation
		// provided by its parent class
		
		parents.marriage();
		
		
		
	}

}
