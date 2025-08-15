package com.loa.ConstructorExmp;

public class Draw {
	//Constructor Overloading
	
	String todraw;
	
	Draw(){
		System.out.println("Im a No argument constructor");
	}
	
	Draw(String drawString){
		todraw=drawString;
		System.out.println(todraw);
	}
	
	public static void main(String[] args) {
	Draw obj1=new Draw();
	Draw obj2=new Draw("Triangle");
	
	
	

	
	}

}
