package com.codegnan.javaapp20022026.program;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class MainProgram2 {

	public static void main(String[] args) {
		
		HashSet hashSet = new HashSet();
		hashSet.add("Hello");
		hashSet.add(10);
		hashSet.add(10.12);
		hashSet.add("Hi");
		hashSet.add(44);
		hashSet.add('d');
		hashSet.add(true);
		System.out.println("HashSet Elements: " + hashSet);
		Iterator iterator = hashSet.iterator();
		while (iterator.hasNext()) {
			Object object = iterator.next();
			
			if (object instanceof String) {
				iterator.remove();
			}
		}
		
		System.out.println("HashSet Elements: " + hashSet);
		
//		for (Object object : hashSet) {
//			if (object instanceof Integer) {
//				//Integer i = (Integer) object;
//				int i = (Integer) object;
//				System.out.println("Integer: " + i);
//			} else if (object instanceof Double) {
//				//Double d = (Double) object;
//				double d = (Double) object;
//				System.out.println("Double: " + d);
//			} else if (object instanceof Character) {
//				Character c = (Character) object;
//				System.out.println("Character: " + c);
//			} else if (object instanceof Boolean) {
//				Boolean b = (Boolean) object;
//				System.out.println("Boolean: " + b);
//			} else if (object instanceof String) {
//				String s = (String) object;
//				System.out.println("String: " + s);
//			}
//		}
		
		/*Iterator iterator = hashSet.iterator();
		while (iterator.hasNext()) {
			Object object = iterator.next();
			
			if (object instanceof Integer) {
				//Integer i = (Integer) object;
				int i = (Integer) object;
				System.out.println("Integer: " + i);
			} else if (object instanceof Double) {
				//Double d = (Double) object;
				double d = (Double) object;
				System.out.println("Double: " + d);
			} else if (object instanceof Character) {
				Character c = (Character) object;
				System.out.println("Character: " + c);
			} else if (object instanceof Boolean) {
				Boolean b = (Boolean) object;
				System.out.println("Boolean: " + b);
			} else if (object instanceof String) {
				String s = (String) object;
				System.out.println("String: " + s);
			}
		}*/
		
		
		
		
		
		
		
	//	HashSet<Integer> hashSet=new HashSet();
//		hashSet.add("Hello");
//		hashSet.add(10);
//		hashSet.add(10.2);		
//		hashSet.add("Hi");
//		hashSet.add(44);
//		hashSet.add('d');
//		hashSet.add(true);
//		System.out.println("HashSet elements :"+hashSet);
//		boolean isFound=hashSet.contains("Hi");
//		System.out.println(isFound);
//		isFound=hashSet.contains('r');
//		System.out.println(isFound);
//		System.out.println(hashSet.contains('d'));
//		hashSet.add(10);
//		hashSet.add(20);
//		hashSet.add(30);
//		hashSet.add(40);
//		hashSet.add(50);
//		System.out.println("HashSet elements :"+hashSet);
//		Iterator<Iterator> iterator=hashSet.iterator();
//		while(iterator.hasNext()) {
//			Object obj=iterator.next();
//			System.out.println(obj);
//		}
//		for(Integer object:hashSet ) {
//			System.out.println(object);
//		}
//		Iterator iterator=hashSet.iterator();
//		while(iterator.hasNext()) {
//			Object obj=iterator.next();
//			System.out.println(obj);
//		}
//		
		
		
//		HashSet hashSet=new HashSet();
//		hashSet.add("Hello");
//		System.out.println(hashSet.add("Hello"));
//		hashSet.add(10);
//		hashSet.add(10.2);
//		System.out.println(hashSet.add(55));
//		hashSet.add("Hi");
//		hashSet.add(44);
//		hashSet.add('d');
//		hashSet.add(true);
//		hashSet.add("Hello");
//		System.out.println(hashSet.add("Hello"));
//		//System.out.println("HashSet elements are :" +hashSet);
	//	HashSet hashSet=new HashSet();
//		System.out.println("hashset elements are:"+hashSet);
//		System.out.println("hashset size is "+hashSet.size());
//		System.out.println(hashSet.isEmpty());
//		hashSet.add("Hello");
//		hashSet.add(10);
//		hashSet.add(10.2);
//		hashSet.add("Hi");
//		hashSet.add(44);
//		hashSet.add('d');
//		hashSet.add(true);
//		System.out.println("HashSet elements are :" +hashSet);
//		System.out.println("hashset size is "+hashSet.size());
//		System.out.println(hashSet.isEmpty());
//		
//		hashSet.add(8989);
//		hashSet.add('x');
//		System.out.println("HashSet elements are :" +hashSet);
//		System.out.println("hashset size is "+hashSet.size());
//		System.out.println(hashSet.isEmpty());
//		
//		hashSet.add('r');
//		System.out.println("HashSet elements are :" +hashSet);
//		System.out.println("hashset size is "+hashSet.size());
//		System.out.println(hashSet.isEmpty());
//		hashSet.clear();
//		hashSet.remove("Hello");
//		hashSet.remove(44);
//		hashSet.add("sadaf");
//		System.out.println(hashSet.remove('e'));
//		System.out.println("HashSet elements are :" +hashSet);
//		System.out.println("hashset size is "+hashSet.size());
//		System.out.println(hashSet.isEmpty());
//		//System.out.println(hashSet.clear());
		
//		ArrayList arrayList = new ArrayList(); 
//		arrayList.add("Hello");
//		System.out.println(arrayList.add("Hello"));
//		arrayList.add(10);
//		arrayList.add(10.12);
//		arrayList.add("Hi");
//		arrayList.add(44);
//		arrayList.add('d');
//		arrayList.add(true);
//		arrayList.add("Hello");
//		System.out.println(arrayList.add("Hello"));
//		System.out.println("ArrayList Elements: " + arrayList);
//		

	}

}
