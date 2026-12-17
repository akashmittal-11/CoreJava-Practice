package class2;

public class LargestNumber {

	public static void main(String[] args) {
// Declare three numbers: 10, 25 and 15. Find the largest number using if-else and logical operators. HintShow solution

		int a = 100;
		int b = 25;
		int c = 105;

		if (a >= b && a >= c) {
			System.out.println(a);
		}

		else if (b >= a && b >= c) {
			System.out.println(b);
		}

		else {
			System.out.println(c);
		}

	}

}
