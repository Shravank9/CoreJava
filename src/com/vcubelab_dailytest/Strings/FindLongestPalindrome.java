package com.vcubelab_dailytest.Strings;

import java.util.Scanner;

public class FindLongestPalindrome {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the String :");
		String str = sc.next();

		String result = "";

		for (int i = 0; i < str.length(); i++) {

			for (int j = i + 1; j <= str.length(); j++) {

				String sub = str.substring(i, j);
				String reverse = "";

				for (int k = sub.length() - 1; k >= 0; k--) {
					reverse += sub.charAt(k);

				}
				
				if (sub.equals(reverse)) {
					if (result.length() < sub.length()) {
						result = sub;

					}
				}
			}

		}

		System.out.println("Longest Palindrome -> " + result);
		sc.close();

	}

}
