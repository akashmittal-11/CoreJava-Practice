package javaTest.AutomationSeleniumFramework;

public class APITest extends BaseTest{

    private int expectedStatusCode;
    private int actualStatusCode;
    
	public APITest(String testCaseId, String testCaseName,int expectedStatusCode,int actualStatusCode) {
		super(testCaseId, testCaseName);
		this.expectedStatusCode = expectedStatusCode;
		this.actualStatusCode = actualStatusCode;
	}

	@Override
	public boolean executeTest() {
		return expectedStatusCode == actualStatusCode;
	}

}
