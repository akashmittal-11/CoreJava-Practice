package javaTest.AutomationSeleniumFramework;

public class PerformanceTest extends BaseTest{

    private int expectedResponseTime;
    private int actualResponseTime;
    
	public PerformanceTest(String testCaseId, String testCaseName, int expectedResponseTime, int actualResponseTime) {
		super(testCaseId, testCaseName);
		this.expectedResponseTime = expectedResponseTime;
		this.actualResponseTime = actualResponseTime;
	}

	@Override
	public boolean executeTest() {
		return expectedResponseTime<=actualResponseTime;
	}

	public static void main (String[]args) {
		BaseTest[] tests = {new UITest("UI_TC_01", "Check Login Functionality", "Success", "Success"),
				new UITest("UI_TC_02", "Check Logout Functionality", "Success", "Failed"),
				new APITest("AP_TC_01", "Post Request", 201, 201), 
				new APITest("AP_TC_02", "Get Request", 200, 404), 
				new PerformanceTest("PT_TC_01", "Load Testing", 500, 305),
				new PerformanceTest("PT_TC_02", "Stress Testing", 500, 600)};
		
		for(BaseTest test:tests) {
			test.runTest();
		}
		
		int totalCase = tests.length;
		int passed = 0;
		int failed = 0;
		
		 for (BaseTest test : tests) {

	            if (test.getStatus().equals("Passed")) {

	                passed++;

	            } else {

	                failed++;

	            }
	        }
		 System.out.println();
		 System.out.println("Total test cases: "+totalCase);
		 System.out.println("Passed Tests: "+passed);
		 System.out.println("Failed Tests: " +failed);
		
	        double passPercentage = (passed * 100.0) / totalCase;
	        System.out.println();
	        System.out.println("Passs Percentage: "+passPercentage+"%");

		 
	}

}
