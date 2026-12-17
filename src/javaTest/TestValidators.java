package javaTest;

public class TestValidators {

	public void validate(int a, int b) {
		System.out.println(a == b);
	}

	public void validate(String a, String b) {
		System.out.println(a.equals(b));
	}

	public void validate(boolean a, boolean b) {
		System.out.println(a == b);
	}

	public static void main(String[] args) {
		TestValidators test = new TestValidators();
		test.validate(200, 200);
		test.validate("Success", "Failed");
		test.validate(true, true);

	}

}
