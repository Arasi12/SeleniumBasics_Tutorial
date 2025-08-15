package StringExample;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class StringmethodsExample {

	public static void main(String[] args) {
		String nameString="smohanprasath"; //String Literal
		
		//returns Charactervalue of particular index(Index starts from 0)
		System.out.println(nameString.charAt(1));

		//returns string length
		System.out.println(nameString.length());
		
		//check equality
		System.out.println(nameString.equals("Mohan"));
		
		//check equality while ignoring case sensitivity
		System.out.println(nameString.equalsIgnoreCase("SMOHANPRASATH"));
		
		//Check if string is empty or not
		System.out.println(nameString.isEmpty());
		
		//returns true or false
		System.out.println(nameString.contains("S"));
		
		//take a particular portion of string
		System.out.println(nameString.substring(1));
		
		
		//take a particular portion of string with beginning and end index
		System.out.println(nameString.substring(1,6));
		
		
		//appends string to given string
		System.out.println(nameString.concat("Arasi"));
//		nameString=nameString.concat("Arasi");
//		System.out.println(nameString);
		
		//replaces existing char with given char
		System.out.println(nameString.replace("p", "P"));
		
		
		//find a position of character in a string
		System.out.println(nameString.indexOf("h"));
		
		//find the character specified from index position
		System.out.println(nameString.indexOf("a",5));
		System.out.println(nameString.indexOf('o',1));
		System.out.println(nameString.indexOf("sath",0));
		
		String name2=" Arasi ";
		System.out.println(name2);
		//trims the white spaces before and after
		System.out.println(name2.trim());
		
		
		//convert the given data type to string ***
		System.out.println(String.valueOf(name2));
		
		//upper to lower
		String upperString="NOLAN";
		System.out.println(upperString.toLowerCase());
		String lowerString="christopher";
		System.out.println(lowerString.toUpperCase());
		
		
		//Retruns a joined String with a Given Delimiter
		String fruits = String.join("-", "Orange", "Apple", "Mango");
		System.out.println(fruits);
		String date = String.join("/", "12", "08", "1998");
		System.out.println(date);
		
		//Split
		String splitString1="Am,I,good,at,teaching?";
		String splitString2="Am I good at speaking?";
		String[] finalStrings1=splitString1.split(", ");
		for (String string1 : finalStrings1) {
			System.out.println(string1);
		}
		
		System.out.println("\n ------------------------ \n");
		String[] finalStrings2=splitString2.split(" ");
		for (String string1 : finalStrings2) {
			System.out.println(string1);
		}
		
	}

}
