package class4;

import java.util.Arrays;

public class ArraysAndString {

	static int i;
	static int j;

	public static void printNumbers() {

//		Print every element of the array {10, 20, 30, 40, 50}.

		int[] numbers = { 10, 20, 30, 40, 50 };

		for (i = 0; i < numbers.length; i++) {

			System.out.println(numbers[i]);
		}
	}

	public static void sumAndAverage() {

//		Find the sum and average of {10, 20, 30, 40, 50}

		int[] numbers = { 10, 20, 30, 40, 50 };
		int sum = 0;
		double average = 0;
		for (int number : numbers) {

			sum += number;
		}

		average = sum / numbers.length;
		System.out.println("Sum is: " + sum);
		System.out.println("Average is: " + average);

	}

	public static void largestAndSmallest() {
//		Find the largest and smallest values in {45, 12, 89, 5, 32}.
		int[] numbers = { 45, 12, 89, 5, 32 };
		int max = numbers[0];
		int min = numbers[0];
		for (i = 0; i < numbers.length; i++) {

			if (numbers[i] > max)

				max = numbers[i];

			if (numbers[i] < min)

				min = numbers[i];

		}
		System.out.println("Largest number is: " + max);
		System.out.println("Smallest number is: " + min);
	}

	public static void reverseAnArray() {
//		Print {1, 2, 3, 4, 5} in reverse order without changing the original array
		int[] numbers = { 1, 2, 3, 4, 5 };

		for (i = numbers.length - 1; i >= 0; i--) {

			System.out.print(numbers[i]);
		}
	}

	public static void countOddEven() {

//		Count the even and odd numbers in {10, 15, 20, 25, 30}
		int numbers[] = { 10, 15, 20, 25, 30 };
		int odd = 0;
		int even = 0;

		for (int number : numbers) {

			if (number % 2 == 0) {
				even++;
			} else {
				odd++;
			}

		}
		System.out.println("Even numbers are: " + even);
		System.out.println("Odd numbers are: " + odd);

	}

	public static void secondLargestNumber() {
//		Find the second-largest distinct value in {10, 50, 30, 50, 40}
		boolean found = false;
		int[] numbers = { 10, 50, 30, 50, 40 };

		Arrays.sort(numbers);
		int max = numbers[numbers.length - 1];

		for (i = numbers.length - 2; i >= 0; i--) {
			if (numbers[i] < max) {
				found = true;
				System.out.println("Second largest number is: " + numbers[i]);
				break;
			}
		}
		if (!found)
			System.out.println("No Second Largest Number");

	}

	public static void sumOf2DArray() {

//		Calculate the sum of {{1, 2, 3}, {4, 5, 6}}.

		int[][] numbers = { { 1, 2, 3 }, { 4, 5, 6 } };
		int sum = 0;

		for (int[] number : numbers) {

			for (int n : number) {
				sum += n;
			}
		}
		System.out.println(sum);
	}

	public static void reverseString() {

//		Reverse the String Automation using a for loop

		String text = "Automation";
		String reverse = "";
		int size = text.length();
		for (i = size - 1; i >= 0; i--) {
			reverse += text.charAt(i);
		}
		System.out.print(reverse);
	}

	public static void checkPalindrome() {
//		Check whether Racecar is a palindrome, ignoring case
		String text = "Racecar";
		text = text.toLowerCase();
		boolean isPalindrome = false;
		String reverse = new StringBuilder(text).reverse().toString();
		if (text.equalsIgnoreCase(reverse)) {
			isPalindrome = true;
		}
		System.out.println("Is Test Palindrome? - " + isPalindrome);
	}

	public static void countVowelsAnConsonants() {

//		Count vowels and consonants in Selenium.
		int vowels = 0;
		int consonants = 0;
		String text = "Selenium".toLowerCase();
		text.toCharArray();
		char[] text_arr = text.toCharArray();
		for (char c : text_arr) {
			if (c >= 'a' && c <= 'z') {
				if ("aeiou".indexOf(c) >= 0)
					vowels++;
				else {
					consonants++;
				}
			}
		}
		System.out.println("Vowels in " + text + " are: " + vowels);
		System.out.println("Consonants in " + text + " are: " + consonants);
	}

	public static void printDuplicateCharacters() {
//		Find duplicate characters in programming, printing each duplicate only once.
		String text = "programming";
		String printed = "";

		for (i = 0; i < text.length(); i++) {

			char c = text.charAt(i);

			for (j = i + 1; j < text.length(); j++) {

				if (c == text.charAt(j)) {
					if (printed.indexOf(c) == -1) {
						printed += c;
					}
				}

			}
		}
		System.out.println(printed);

	}

	public static void countWords() {

//		Count the words in Java is useful for automation testing
		String text = "   Java   is  useful  for     automation    testing   ";
		String[] words = text.trim().split("\\s+");
		/*
		 * text.trim() = removes leading and trailing spaces from a String.
		 * split("\\s+") = method divides a String into multiple parts based on a
		 * specified delimiter or regular expression.
		 */
		int len = words.length;
		System.out.println(text.isBlank() ? 0 : len);
	}

	public static void reverseWord() {
//		Convert Java Selenium into avaJ muineleS without changing word order
		String text = "Java Selenium";
		String[] words = text.split(" ");
		for (String w : words) {
			String word = new StringBuilder(w).reverse().toString();
			System.out.print(word + " ");
		}
	}

	public static void extractString() {

		String text = "Akash Mittal";
		String orderId = "Order ID: ORD12345";
		String extr_id = orderId.substring(orderId.indexOf(":") + 1);
		System.out.println("Extracted Order id is: " + extr_id.trim());
		String extr = text.substring(text.indexOf("h") + 1);
		System.out.println(extr.trim());
	}

	public static void compareCodes() {
//		Compare expected codes {200, 201, 404, 200} with actual codes {200, 400, 404, 500}. Print the result for each test.
		int[] expectedCodes = { 200, 201, 404, 200 };
		int[] actualCodes = { 200, 400, 404, 500 };
		for (i = 0; i < expectedCodes.length; i++) {
			boolean results = expectedCodes[i] == actualCodes[i];
			int id = i + 1;
			System.out.println("TC_" + id + " is " + results);
		}
	}

	public static void main(String[] args) {
//		printNumbers();
//		sumAndAverage();
//		largestAndSmallest();
//		reverseAnArray();
//		countOddEven();
//		secondLargestNumber();
//		sumOf2DArray();
//		reverseString();
//		checkPalindrome();
//		countVowelsAnConsonants();
//		printDuplicateCharacters();
//		countWords();
//		reverseWord();
//		extractString();
		compareCodes();

	}

}
