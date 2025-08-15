package com.loa.ConstructorExmp;

public class Animal {
//Parameterized Constructor
	
	String Animalname;
	String animalType;
	
	 Animal(String name, String type) {
		 Animalname=name;
		 animalType=type;
	}
	
	 public void sayaboutanimal() {
		System.out.println("Animal name : "+Animalname);
		System.out.println("Animal Type : "+animalType);
	}
	 
	 
	public static void main(String[] args) {
		Animal obj=new Animal("Nemo", "Fish");
		obj.sayaboutanimal();
		
		
		
	}

}
