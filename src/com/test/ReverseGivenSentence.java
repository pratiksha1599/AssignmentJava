package com.test;

public class ReverseGivenSentence {
	public static void main(String[] args) {

		//Program to reverse a given sentence 
		String str = "Mumbai is big city";

		String[] word = str.split(" ");
		for (int i = word.length - 1; i >= 0; i--) {
			System.out.print(word[i] + " ");

		}
	}
}
