package polymorphismExample;

public class CompiletimePolymorphism {
//Method Overloading
	
	public int calculate(int a,int b,int c) {		
		return a+b+c;
	}
	
	public int calculate(int a,int b) {
		return a+b;
	}
	
	public float calculate(float a,float b) {
		return a*b;
	}
	
	public static void main(String[] args) {
		CompiletimePolymorphism object=new CompiletimePolymorphism();
		System.out.println(object.calculate(1, 2, 3));
		System.out.println(object.calculate(5, 5));
		System.out.println(object.calculate(5.12f, 8.15f));
	}

}
