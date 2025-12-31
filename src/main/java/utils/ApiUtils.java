package utils;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class ApiUtils {

	public static Response get(String endpoint) {
		return given().when().get(endpoint);
	}

	public static Response post(String endpoint, Object body) {
		return given().body(body).when().post(endpoint);
	}

	public static Response put(String endpoint, Object body) {
		return given().body(body).when().put(endpoint);
	}

	public static Response delete(String endpoint) {
		return given().when().delete(endpoint);
	}

}
