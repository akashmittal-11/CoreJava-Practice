package javaTest.SeleniumFramework;

public class LoginPage extends BasePage {
		
	private final String usernameLoc = "#username";
	private final String passwordLoc = "#password";
	private final String loginLoc = "#loginButton";
	
	
	public void login(String username, String password) {
		type(usernameLoc, username);
		type(passwordLoc, password);
		click(loginLoc);
		System.out.println("Login Action Completed.");
	}
		

}
