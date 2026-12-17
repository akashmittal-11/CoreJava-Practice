package javaTest.AutomationFramework;

public class ApiValidator {

	final void validateStatus(int expectedCode, int actualCode) {
		System.out.println("Expected Code is: " + expectedCode);
		System.out.println("Actual Code is: " + actualCode);
		boolean result = expectedCode == actualCode;
		if (result) {
			System.out.println("Result: Passed");
		} else {
			System.out.println("Result: Failed");
		}

	}
}
