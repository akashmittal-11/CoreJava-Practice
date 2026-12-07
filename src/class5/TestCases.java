package class5;

public class TestCases {

	int testCaseId;
	int expectedStatus;
	int actualStatus;
	
	public TestCases(int testCaseId, int expectedStatus, int actualStatus) {
		this.testCaseId = testCaseId;
		this.expectedStatus = expectedStatus;
		this.actualStatus = actualStatus;
	}
	public boolean isPassed() {
		return expectedStatus == actualStatus;
	}
	
	public static void main(String[] args) {
	
		TestCases tcs = new TestCases(1, 200, 404);
		System.out.println("Is Test case passed: " +tcs.isPassed());

	}

}
