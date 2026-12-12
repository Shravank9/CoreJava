package com.vcubelab_dailytest.Strings;

import java.util.Scanner;

public class MoveDigitsToEnd {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the compresses String: ");
		String str = sc.next();

		String number = "";
		String letters = "";

		for (int i = 0; i < str.length(); i++) {

			char c = str.charAt(i);

			if (Character.isDigit(c)) {

				number += c;

			} else if (Character.isLetter(c)) {
				letters += c;

			}
		}
		System.out.println("Compressed String Move Digits To End : " + letters + number);
		sc.close();

	}

}
//Today’s Assignment
//
//JAVA
//Move all digits to the end without changing the order of other characters.
//Input: a1b2c3d
//Output: abcd123
//Javascript 
//1.Write a JavaScript program to:
//Declare name using var.
//Declare age using let.
//Declare country using const.
//Print all the values.
//Change the values of name and age and print them again