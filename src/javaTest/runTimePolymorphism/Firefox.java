package javaTest.runTimePolymorphism;

public class Firefox  extends Browser {

	@Override
	public void launch() {
		System.out.println("Launching Firefox Browser");
	}
	
	@Override
	public void closeBrowser() {
		System.out.println("Firefox Closed");
	}


}
