package javaTest.SeleniumFramework;

public abstract class BasePage {
	
	protected void click(String locator) {
		System.out.println("Clicking " + locator);
	}
	
	protected void type(String locator, String value) {
		if(locator.contains("password")) {
			System.out.println("Typing ****** into " + locator);
			
		}
		else {
			System.out.println("Typing " +value+" into " + locator);
			
		}
	}
	
	

}
