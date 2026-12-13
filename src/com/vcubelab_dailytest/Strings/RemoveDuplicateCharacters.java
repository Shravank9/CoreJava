
package com.vcubelab_dailytest.Strings;

import java.util.Scanner;

public class RemoveDuplicateCharacters {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the String : ");
		String str = sc.nextLine();

		String result = "";

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);

			if (str.indexOf(c) == str.lastIndexOf(c)) {

			    result += c;


			} else {

				if (result.indexOf(c) == -1) {
					result += c;

				}

			}

		}
		System.out.println(result);

		sc.close();

	}

}
//Today's Assignment 
//
//Java 
//
//1.Remove All Duplicate Characters From a String
//      Input:  "programming"   Output: "progamin"
//
//2.Arrange Words Based on Numbers in the Sentence
//Example: Input: "going3 to2 Hyderabad5 i1 am2" → Output: "i am to going Hyderabad"