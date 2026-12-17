package javaTest.Interfaces;

public class HTMLReport implements ReportGenerator{

	@Override
	public void generateReport() {
		System.out.println("HTML report generated.");
	}

}
