package javaTest.AutomationFramework;

public class UserApiValidator extends ApiValidator {

	public static void main(String[] args) {

		UserApiValidator api = new UserApiValidator();
		System.out.println("Base URL: " + FrameworkConstants.base_url);
		System.out.println("Timeout: " + FrameworkConstants.timeout + " Seconds");
		api.validateStatus(FrameworkConstants.successCode,FrameworkConstants.successCode);
		api.validateStatus(FrameworkConstants.successCode,FrameworkConstants.notFoundCode);


	}

}
