package javaTest.RestAssuredFramework;

public class UserEndpoints extends BaseApi implements CrudOperations {

	public UserEndpoints(String baseUrl) {
		super(baseUrl);
	}

	@Override
	public int create(int id) {
		int code = 201;
		return code;
	}

	@Override
	public int read(int id) {
		int code = 200;
		return code;
	}

	@Override
	public int update(int id) {
		int code = 200;
		return code;
	}

	@Override
	public int delete(int id) {
		int code = 204;
		return code;
	}

	public static void validateStatus(String method, int id, int expected, int actual) {

		String result;

		if (expected == actual) {

			result = "Passed";

		} else {

			result = "Failed";

		}

		System.out.println(method + " /user/" + id + " - " + actual + " - " + result);

	}

	public static void main(String[] args) {
		String baseUrl = "https://example.com";
		int id = 101;
		CrudOperations api = new UserEndpoints(baseUrl);
		int postStatus = api.create(id);
		int getStatus = api.read(id);
		int updateStatus = api.update(id);
		int deleteStatus = api.delete(id);
		validateStatus("POST", id, 201, postStatus);
		validateStatus("GET", id, 200, getStatus);
		validateStatus("PUT", id, 201, updateStatus);
		validateStatus("DELETE", id, 201, deleteStatus);

	}

}
