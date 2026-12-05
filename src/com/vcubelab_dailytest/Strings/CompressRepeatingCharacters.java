package com.vcubelab_dailytest.Strings;

import java.util.Scanner;

public class CompressRepeatingCharacters {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the String : ");
		String str = sc.nextLine();

		String result = "";
		char c = 0;

		int count = 1;

		for (int i = 0; i < str.length() - 1; i++) {

			if (str.charAt(i) == str.charAt(i + 1)) {
				count++;

			} else {
				result += str.charAt(i);
				result += count;
				count = 1;
			}
		}

		result += str.charAt(str.length() - 1);
		result += count;
		
		System.out.println("Compressed String : " + result);

		sc.close();

	}

}
//2.Compress Repeating Characters
//Example: Input: "aaabbbbccccc" → Output: "a3b4c5"