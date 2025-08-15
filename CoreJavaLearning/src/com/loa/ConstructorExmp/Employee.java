package com.loa.ConstructorExmp;

public class Employee {
//No Argument constructor or Non Parameterized constructor
	int empId;
	String empName;
	
	
	Employee() {
		
		empId=2227141;
		empName="Arasi";
		System.out.println("Im No Argument constructor");
	}
	
	public static void main(String[] args) {
		Employee employee=new Employee();
		System.out.println(employee.empId);
		System.out.println(employee.empName);
	}

}
