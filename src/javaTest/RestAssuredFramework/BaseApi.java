package javaTest.RestAssuredFramework;

public abstract class BaseApi {
	
	private final String baseUrl;
	
	public BaseApi(String baseUrl) {
		this.baseUrl = baseUrl;
	}
	
	protected String getBaseUrl() {
		return baseUrl;
	}

}
