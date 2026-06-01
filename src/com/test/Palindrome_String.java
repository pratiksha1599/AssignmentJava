package com.test;

public class Palindrome_String {

	public static void main(String[] args) {

		String str = "momonn";
		String r = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			r = r + str.charAt(i);
		}
		System.out.println("reverse a string:" + r);

		if (r.equals(str)) {
			System.out.println("String is palindrome");
		} else {
			System.out.println("String is not palindrome");
		}
	}
}


