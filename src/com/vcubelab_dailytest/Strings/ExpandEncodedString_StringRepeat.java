package com.vcubelab_dailytest.Strings;

import java.util.Scanner;

public class ExpandEncodedString_StringRepeat {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Encoded String");
		String str = sc.nextLine();

		String result = "";
		char currentchar = 0;
		String number = "";

		for (int i = 0; i < str.length(); i++) {

			char c = str.charAt(i);

			if (Character.isLetter(c)) {

				if (number.length() > 0) {

					int num = Integer.parseInt(number);
					result += String.valueOf(currentchar).repeat(num);
					number = "";
				}
				currentchar=c;

			} else if (Character.isDigit(c)) {
				number = number + c;

			}

		}
		
		if(number.length()>0) {
			int num = Integer.parseInt(number);
			result += String.valueOf(currentchar).repeat(num);
			
			
		}
		System.out.println("Expanded String: " + result);

		sc.close();

	}

}
