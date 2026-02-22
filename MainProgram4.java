package com.codegnan.javaapp20022026.program;

import java.util.HashMap;

public class MainProgram4 {
	public static void main(String[] args) {
		HashMap  hashMap = new HashMap();
		hashMap.put(101, "Hello");
		hashMap.put(99, 'x');
		hashMap.put(true, "Hello");
		hashMap.put('e', true);
		hashMap.put(101, "Hello");
		hashMap.put("Hello", 99.99);
		System.out.println("HashMap Elements: " + hashMap);
		
	}

}
