package javaTest.Interfaces;

public class ConsoleReport implements ReportGenerator {

	@Override
	public void generateReport() {
		System.out.println("Console report generated.");

	}

}
