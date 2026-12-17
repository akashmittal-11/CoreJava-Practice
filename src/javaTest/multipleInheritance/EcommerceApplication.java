package javaTest.multipleInheritance;

public class EcommerceApplication extends WebApplication{
	
	public void addToCart(String product) {
		System.out.println(product+ " added to Cart");
	}
	
	public static void main (String[] args) {
		
		EcommerceApplication application = new EcommerceApplication();
		application.launchApplication();
		application.openBrowser("Chrome");
		application.addToCart("iPhone");
	}

}
