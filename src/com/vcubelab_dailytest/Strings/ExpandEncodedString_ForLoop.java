package com.vcubelab_dailytest.Strings;

import java.util.Scanner;

public class ExpandEncodedString_ForLoop {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Encoded String");
		String str = sc.nextLine();

		String result = "";
		char currentchar = 0;
		String number = "";

		for (int i = 0; i < str.length(); i++) {

			if (Character.isDigit(str.charAt(i))) {

				number = number + str.charAt(i);

			} else if (Character.isLetter(str.charAt(i))) {

				if (number.length() > 0) {

					int num = Integer.parseInt(number);

					for (int j = 0; j < num; j++) {
						result = result + currentchar;

					}
					number = "";
				}
				currentchar = str.charAt(i);

			}

		}

		if (number.length() > 0) {

			int num = Integer.parseInt(number);

			for (int j = 0; j < num; j++) {
				result = result + currentchar;

			}
		}

		System.out.println("Expanded String: " + result);

		sc.close();

	}

}
