package com.test;

public class NumberToWordConvertion {
	public static void main(String[] args) {

		
		//Number to word convertion
		
		String number="12345";
		
		String words[]= {"Zero", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine"};
		
		
		
		String num=String.valueOf(number);
		
		for(int i=0;i<num.length();i++) {
			int digit=num.charAt(i)-'0';
			System.out.print(words[digit]+ " ");
		}
	}
}
