package com.lao.javaLearning;

public class CollectAmount_2 {
	// Return Type Example
	 Integer money=1000;
	 String nameString="Kemu Makki";
	
	public String collectnameandgiveme() {
		return nameString;		
	}
	
	public Integer collectamountandgiveittome() {
		//System.out.println("Collected amount :"+amount);
		return money;
	}

	public static void main(String[] args) {
		
		CollectAmount_2 amount_2=new CollectAmount_2();
		Integer totalmoney=amount_2.collectamountandgiveittome();
		System.out.println(totalmoney);
		
		String getname=amount_2.collectnameandgiveme();
		System.out.println(getname);

	}

}
