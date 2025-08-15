package com.loa.ConstructorExmp;

public class ABC_Childclass extends ABC_ParentClass {

	ABC_Childclass(){
		super();
		System.out.println("Child");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ABC_Childclass obj=new ABC_Childclass();
	}

}
