package javaTest.Interfaces;

public class PDFReport implements ReportGenerator{

	@Override
	public void generateReport() {
		System.out.println("PDF report generated.");		
	}
	
	public static void main (String[] args) {
		ReportGenerator consoleReport = new ConsoleReport();
		ReportGenerator htmlReport = new HTMLReport();
		ReportGenerator pdfReport = new PDFReport();
		consoleReport.generateReport();
		htmlReport.generateReport();
		pdfReport.generateReport();
	}
	
}
