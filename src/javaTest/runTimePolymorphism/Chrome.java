package javaTest.runTimePolymorphism;

public class Chrome extends Browser {

	@Override
	public void launch() {
		System.out.println("Launching Chrome Browser");
	}
	
	@Override
	public void closeBrowser() {
		System.out.println("Chrome Closed");
	}
}
