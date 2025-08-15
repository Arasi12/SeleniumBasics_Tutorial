package CollectionExample;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListexample {

	/**
	 * LinkedList is implemented using Doubly linked list. This is best suited for insertion and deletion operations.
	 * Unlike ArrayList, this is not the best for retrieving the data.
	 * All the collections implements Serializable and cloneable Interfaces.
	 *  LinkedList also implements those Interfaces but not RandomAccess Interface.
	 */
	
	/*
	 * LinkedList performs the worst if the operation is retrieval of data.
	 * Hence if our requirement is to fetch data, we should use ArrayList.
	 * But LinkedList is the best choice if we have requirements of adding and 
	 * removing data very often. In this case we should avoid ArrayList
	 */

	
	
	
	
	
	public void name() {
		LinkedList<String> list1=new LinkedList<String>();
		list1.add("Tigor");
		list1.add("Zest");
		list1.add("Bolt");
		list1.add("Tiago");
		System.out.println(list1);
		
		//Add element to First position
		list1.addFirst("Punch");
		
		//Add Element to Last Position
		list1.addLast("Nexon");
		
		System.out.println(list1);
		
		//Get First value
		System.out.println(list1.getFirst());
		//Get First value using Index position
		System.out.println(list1.get(0));
		
		//removefirst and Remove Last
		System.out.println(list1.removeFirst());
		System.out.println(list1.removeLast());
		
		System.out.println(list1);
		
		//Poll method and Pollfirst deleted the first element in the list
		System.out.println(list1.poll());
		System.out.println(list1.pollFirst());

		//PollLast deletes last element in the list
		System.out.println(list1.pollLast());
		
		System.out.println(list1);
		//Remove deletes the first element
		list1.remove();
		System.out.println(list1);
		
		
		//Adding
		list1.add("A");
		list1.addFirst("B");
		list1.add("C");
		list1.add("D");
		list1.add("E");
		list1.add("F");
		list1.add("A");
		list1.add("L");
		list1.add("A");
		list1.addLast("Z");		
		System.out.println(list1);
		
		//remove First occurrence
		list1.removeFirstOccurrence("A");
		
		System.out.println("Remove first occurrence : "+list1);
		//remove Last occurrence
		list1.removeLastOccurrence("A");
		
		System.out.println("Remove last occurrence : "+list1);
		
		
	}
	
	public void iteratelinkedlist() {
		LinkedList<String> myLinkedList=new LinkedList<String>();
		myLinkedList.add("A");
		myLinkedList.add("B");
		myLinkedList.add("C");
		myLinkedList.add("D");
		myLinkedList.add("E");
		myLinkedList.add("F");
		myLinkedList.add("G");
		
		//foreach
		System.out.println("Using Foreach");
		for (String string : myLinkedList) {
			System.out.println(string);
		}
		System.out.println("-------------------------------");
		
		//Using normal for loop
		
		System.out.println("Using Simple For loop");
		for (int i=0;i<myLinkedList.size();i++) {
			System.out.println(myLinkedList.get(i));
		}
		System.out.println("-------------------------------");
		
		//Using do While
		System.out.println("Using While");		
		System.out.println("-------------------------------");
		int i=0;
		while (i<myLinkedList.size()) {
			System.out.println(myLinkedList.get(i));
			i++;
		}
		System.out.println("-------------------------------");
		
		//Using Iterator
		System.out.println("Using Iterator");
		Iterator<String> iterator=myLinkedList.iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		System.out.println("-------------------------------");
		
		
		//Using ListIterator
		System.out.println("Using ListIterator forward");
		ListIterator<String> listIterator=myLinkedList.listIterator();
		
		while (listIterator.hasNext()) {
		System.out.println(listIterator.next());
		}
		
		System.out.println("--------------------------------");
		System.out.println("Using ListIterator Backward");
		while (listIterator.hasPrevious()) {
			System.out.println(listIterator.previous());
		}
		System.out.println("--------------------------------");
		
	}
	
	
	
	public static void main(String[] args) {
		LinkedListexample linklist=new LinkedListexample();
		//linklist.name();
		linklist.iteratelinkedlist();
		
		
	}

}
