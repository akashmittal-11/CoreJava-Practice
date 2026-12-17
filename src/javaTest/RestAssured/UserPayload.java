package javaTest.RestAssured;

public class UserPayload {

	private int id;
	private String username;
	private String firstName;
	private String lastName;
	private String email;
	private int status;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public void displayPayload() {
		System.out.println(id + " | " + username + " | " + firstName + " " + lastName + " | " + email + " | " + status);
	}

	// No-Arrgument Constructor
	public UserPayload() {
	}

	// Parameterized Constructor
	public UserPayload(int id, String username, String firstName, String lastName, String email, int status) {
		this.id = id;
		this.username = username;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.status = status;
	}

	public static void main(String[] args) {
		UserPayload user1 = new UserPayload();
		user1.setId(101);
		user1.setUsername("qa_user1");
		user1.setFirstName("Amit");
		user1.setLastName("Sharma");
		user1.setEmail("amit@example.com");
		user1.setStatus(1);
		user1.displayPayload();

		UserPayload user2 = new UserPayload(102, "qa_user2", "Rahul", "Kumar", "rahul@example.com", 1);
		user2.setEmail("qa@example.com");
		user2.displayPayload();
	}
}
