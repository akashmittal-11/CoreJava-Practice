package class5;

import java.util.Arrays;

public class ConstructorsAndMethods {

	public static int additionUsingMethod(int a, int b) {
		int sum = a + b;
		return sum;
	}

	public static boolean isEvenOrOdd(int a) {

		return a % 2 == 0;
	}

	public static int largestNumber(int a, int b, int c) {

		if (a > b && a > c) {
			return a;
		}
		if (b > a && b > c) {
			return b;
		} else {
			return c;
		}
	}

	public static String reverseString(String text) {
		text = text.toLowerCase();
		String newText = "";
		for (int i = text.length() - 1; i >= 0; i--) {
			char c = text.charAt(i);
			newText += c;
		}
		return newText;
	}

	public static boolean checkPalindrome(String text) {
//	Create a boolean method that checks whether a String is a palindrome. Show hintShow solution
		text = text.toLowerCase();
		String revrse = new StringBuilder(text).reverse().toString();
		return text.equals(revrse);
	}

	public static int arraySum(int[] numbers) {
		int sum = 0;

		for (int n : numbers) {
			sum += n;
		}
		return sum;

//		Create a method accepting an int array and returning its sum

	}

	public static boolean comparingArrays(String[] arr1, String[] arr2) {
		return Arrays.equals(arr1, arr2);
	}

//    Method overloading
//	Create three multiply() methods: two integers, three integers and two doubles
	public static int multiply(int a, int b) {
		return a * b;
	}

	public static int multiply(int a, int b, int c) {
		return a * b * c;
	}

	public static double multiply(double a, double b) {
		return a * b;
	}

	static int count = 0;

	public static void countObjects() {
//		Use a static variable to count how many objects have been created.
		count++;
	}

	public static void validateAPICodes(int[] expectedCodes, int[] actualCodes) {
//		Create a reusable method that accepts expected and actual status codes and returns Passed or Failed.
		for (int i = 0; i < expectedCodes.length; i++) {
			int j = i + 1;
			System.out.println(expectedCodes[i] == actualCodes[i] ? "TC_" + j + " is Pass" : "TC_" + j + " is Failed");

		}
	}

	public static double checkPercentage(int passed, int total) {
		double percentage = (passed * 100) / total;
		return percentage;
	}

	public static String getExpectedResults(String[][] data, int row) {

		return data[row][2];
	}

	public static void main(String[] args) {

		System.out.println("20+30 = " + additionUsingMethod(20, 30));
		System.out.println("is 12 Even : " + isEvenOrOdd(12));
		System.out.println("is 15 Even : " + isEvenOrOdd(15));
		System.out.println("Largest number is: " + largestNumber(500, 1000, 200));
		System.out.println("Revrse string of the word Selenium is: " + reverseString("Selenium"));
		System.out.println("Tattarrattat  is a Palindrome: " + checkPalindrome("Tattarrattat"));
		int[] numbers = { 500, 1000, 200, 300 };
		System.out.println("Total sum of 500, 1000, 200, 300 is: " + arraySum(numbers));
		String[] arr1 = { "Home", "Shop" };
		String[] arr2 = { "Shop", "Home" };
		System.out.println("Both arrays are equal: " + comparingArrays(arr1, arr2));
		System.out.println(multiply(10, 5));
		System.out.println(multiply(7, 10, 3));
		System.out.println(multiply(7.0, 7.5));
		countObjects();
		countObjects();
		countObjects();
		countObjects();
		System.out.println("total count is: " + count);
		int[] expectedCodes = { 200, 500, 700, 900, 1300 };
		int[] actualCodes = { 100, 200, 700, 1000, 1300 };
		validateAPICodes(expectedCodes, actualCodes);
		System.out.println("Percentage is: " + checkPercentage(50, 100));
		String[][] data = { { "admin", "Admin123", "Success" }, { "guest", "wrong123", "Failure" } };
		System.out.println(getExpectedResults(data, 0));

	}

}
