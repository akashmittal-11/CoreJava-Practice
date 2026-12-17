package javaTest.multipleInterfaces;

public class UserSession implements LoginActions,LogoutActions{
	
	private boolean isLoggedIn = false;

	@Override
	public void login(String username, String password) {
		if(username.equals("admin")&&password.equals("admin123")) {
			System.out.println("Login Successful");
			isLoggedIn=true;
		}
		
		else {
			System.out.println("Invalid Credentials");
		}
	}
	
	@Override
	public void logout() {
		
		if(isLoggedIn) {
			isLoggedIn = false;
			System.out.println("Logout Successful");
		}
		
		else
		{
			System.out.println("No Active Session");
		}
	}
	
	public boolean getLoginStatus() {
		return isLoggedIn;
	}

	
	
	
	public static void main(String[] args) {
		UserSession session = new UserSession();
		session.login("admin", "admin123");
		session.logout();
		session.login("admin", "test");
		session.logout();
		System.out.println("Login Status is: " +session.getLoginStatus());
	}

}
