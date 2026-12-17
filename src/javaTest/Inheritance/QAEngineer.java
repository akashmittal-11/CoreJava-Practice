package javaTest.Inheritance;

public class QAEngineer extends Employee {

	String testingTools; 
	String experience;
	
	public QAEngineer(String employeeName, String companyName, String testingTools, String experience) {
		super(employeeName, companyName);
		this.testingTools = testingTools;
		this.experience = experience;
		
	}
	
	public void displayDetails() {
		
		System.out.println("Name: " + employeeName);
		System.out.println("Company Name: "+companyName);
		System.out.println("Testing tools: " +testingTools);
		System.out.println("Experience: " +experience);
	}
	
	public static void main(String[] args) {
		QAEngineer qa = new QAEngineer("Akash Mittal", "ABC Technologies", "Selenium with Java", "7.8 years");
		qa.displayDetails();
		

	}

}
