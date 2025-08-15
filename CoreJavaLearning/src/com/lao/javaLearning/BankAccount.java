package com.lao.javaLearning;

public class BankAccount {
//Intro
	Long accountnumber=1234567890l;
	String HolderName="Arasi";
	Integer accountBalance=600;
	
	public void getBalance() {
		System.out.println("Account balance is  "+accountBalance);
	}
	
	public void getholdername() {
		System.out.println("Holder name is "+HolderName);
	}
	
	public void getaccountnumber() {
		System.out.println("Account number"+ accountnumber);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount bankAccount=new BankAccount();
		bankAccount.getBalance();
		bankAccount.getaccountnumber();
		bankAccount.getholdername();
	}

}
