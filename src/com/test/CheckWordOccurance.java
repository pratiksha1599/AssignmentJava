package com.test;

import java.util.HashMap;

public class CheckWordOccurance {
	public static void main(String[] args) {
		// Program to check for word occurrence in each string array
		String[] names = { "Shashi", "Ravi", "Suman", "Shashi", "Suman" };

		HashMap<String,Integer> map = new HashMap<>();
		for(String name:names) {
			if(map.containsKey(name))
			map.put(name, map.get(name)+1);
			else {
				map.put(name, 1);
			}
			
		}
		System.out.println(map);
			
		}
		
		
		
	}

