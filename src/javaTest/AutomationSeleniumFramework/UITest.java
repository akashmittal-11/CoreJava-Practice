package javaTest.AutomationSeleniumFramework;

public class UITest extends BaseTest {

    private String expectedResult;
    private String actualResult;
    
	public UITest(String testCaseId, String testCaseName,String expectedResult, String actualResult) {
		super(testCaseId, testCaseName);
		this.expectedResult = expectedResult;
		this.actualResult = actualResult;
		
	}

	@Override
	public boolean executeTest() {
        return expectedResult.equals(actualResult);
	}
	
	

}
