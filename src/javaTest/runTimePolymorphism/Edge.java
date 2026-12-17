package javaTest.runTimePolymorphism;

public class Edge extends Browser {

	@Override
	public void launch() {
		System.out.println("Launching Edge Browser");
	}

	@Override
	public void closeBrowser() {
		System.out.println("Edge Closed");
	}

	public static void main(String[] args) {
		Browser[] browsers = { new Chrome(), new Firefox(), new Edge() };
		for (Browser browser : browsers) {
			browser.launch();
			browser.closeBrowser();
		}

	}

}
