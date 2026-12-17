package javaTest.AutomationSeleniumFramework;

public abstract class BaseTest implements Executable {

	private String testCaseId;
	private String testCaseName;
	private String status;

	void setup() {
		System.out.println("Setting up: " + testCaseId);
	}

	void teardown() {
		System.out.println("Tearing down: " + testCaseId);

	}

	final void runTest() {
		setup();
		boolean result = executeTest();
		if(result) {
			setStatus("Passed");
		}
		else {
			setStatus("Failed");
		}
		teardown();

	}

	public String getTestCaseId() {
		return testCaseId;
	}

	public String getTestCaseName() {
		return testCaseName;
	}


	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
	public BaseTest(String testCaseId, String testCaseName) {
		this.testCaseId = testCaseId;
		this.testCaseName = testCaseName;
		this.status = "Not Executed";
	}

}
