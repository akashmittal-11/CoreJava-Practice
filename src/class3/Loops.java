package class3;

public class Loops {

	public static void printNumbers() {
//		Program 1: Print numbers from 1 to 10
		int i;
		for(i=1;i<=10;i++) {
			System.out.println(i);
		}
	}
	
	public static void printOddNumbers() {
//		Program 2: Print odd numbers between 1 and 20.
		int i;
		for(i=1;i<=20;i++) {
			
			if(i%2!=0) {
				System.out.println(i);
			}
		}
	}
	
	public static void printMultiplication() {
		
//		Print the multiplication table of 5, from 5 × 1 to 5 × 10.
		int i;

		for(i=1;i<=10;i++) {
			int j=5;
			System.out.println(j +" x "+i+" = "+j*i);
		}
	}
	
	public static void printTotalSum() {
//		Calculate the sum of all numbers from 1 to 10.
		int total_sum = 0;
		int i;
		

		for(i=0;i<=10;i++) {
//			total_sum=total_sum+i;
			total_sum +=i;
		}
		
		System.out.println(total_sum);

	}
	
	public static void printFactorial() {
//		Calculate the factorial of 5 (5 × 4 × 3 × 2 × 1).
		int factorial = 1;
		int i;
		

		for(i=1;i<=5;i++) {
//			factorial=factorial+i;
			factorial *=i;
		}
		
		System.out.println(factorial);
	}
	
	public static void printReverseNumber() {
//		Reverse the number 1234 using a while loop. HintShow solution
		int i=4;
		while(i>=1) {
				System.out.print(i);
				i--;	
		}
	}
	
	public static void passFailTestCase() {
	/*	Execute ten simulated test cases. Even-numbered cases pass and odd-numbered cases fail. 
	 * Print the total passed and failed counts*/
		int i;
		int pass=0;
		int fail=0;
		for(i=1;i<=10;i++) {
			
			if(i%2==0) {
				pass++;
			}
			else {
				fail++;
			}
		}
		System.out.println("Passed test cases are: " +pass);
		System.out.println("Fail test cases are: " +fail);

	}
	
	public static void printSkippedTestCases() {
//		Execute test cases 1 to 10, but skip test cases 4 and 7. 
		int i;
		for(i=1;i<=10;i++) {
			
			if(i==4 || i==7) {
				System.out.println("Test Case " +i+ " is skipped.");
				continue;
			}
			
			System.out.println("Test Case " +i+ " is Executed.");
			
		}
		}
	
	public static void isPrimeNumber() {
//		Check whether 17 is a prime number.
		int number = 17;
		boolean isPrime = number>1;
		
		for(int i=2;i<number;i++) {
			
			if(number%i==0) {
				isPrime=false;
			}
		}
		System.out.println(isPrime ? number + " is Prime" : number + " is not Prime");
//		if(isPrime=true) {
//			System.out.println(number + " is Prime");			
//		}
//		else {
//			System.out.println(number + " is not Prime");
//
//		}
	}
	
	public static void printCountinuesPattern() {		
//		Continuous number pattern
//		Print four rows containing consecutive numbers: 1, then 2 3, then 4 5 6, then 7 8 9 10.
		int number =1;
		for(int i=1;i<=4;i++) {
					
			for(int j=1;j<=i;j++) {
				System.out.print(number + " ");
				number ++;
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
//		printNumbers();
//		printOddNumbers();
//		printMultiplication();
//		printTotalSum();
//		printFactorial();
//		printReverseNumber();
//		passFailTestCase();
//		printSkippedTestCases();
//		isPrimeNumber();
		printCountinuesPattern();

		

	

		

	}
}
