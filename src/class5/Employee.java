package class5;

public class Employee {

	int id;
	String name;

	public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {
		Employee employee = new Employee(101, "Akash");
		System.out.println(employee.id + "  " + employee.name);

	}

}
