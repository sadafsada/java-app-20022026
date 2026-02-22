package com.codegnan.javaapp20022026.program;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class MainProgram {

	public static void main(String[] args) {
		
		HashSet hashSet=new HashSet();
		hashSet.add(10);
		hashSet.add(10.2);
		hashSet.add("Hello");
		hashSet.add("hi");
		hashSet.add(10);
		hashSet.add('e');
		System.out.println(hashSet);
		
		LinkedHashSet linkedHashSet=new LinkedHashSet();
		linkedHashSet.add(10);
		linkedHashSet.add(10.2);
		linkedHashSet.add("Hello");
		linkedHashSet.add("hi");
		linkedHashSet.add(10);
		linkedHashSet.add('e');
		System.out.println(linkedHashSet);
		
		TreeSet treeSet=new TreeSet();
		treeSet.add(10);
		treeSet.add(20);
		treeSet.add(30);
		treeSet.add(40);
		treeSet.add(50);
		System.out.println(treeSet);
		//remove method
		treeSet.remove(50);
		System.out.println(treeSet);
		treeSet.add(60);
		treeSet.add(90);
		treeSet.add(100);
		//treeSet.remove(125);
		
		boolean x=treeSet.remove(125);
		System.out.println(x);
		System.out.println(treeSet);
		//clear method
		treeSet.clear();
		System.out.println(treeSet);
		
		ArrayList arrayList=new ArrayList();
		arrayList.add(10);
		arrayList.add("Sadaf");
		arrayList.add(28);
		arrayList.add('c');
		arrayList.add(19);
		arrayList.add(true);
		
		System.out.println(arrayList);
		//index based
		arrayList.add(2,"sada");
		System.out.println(arrayList);
		//set method
		arrayList.set(1, "SADAF");
		System.out.println(arrayList);
		boolean s=arrayList.contains("SADAF");
		System.out.println(s);
		
		
		
		
		
		
		
		
				
		
		

	}

}
