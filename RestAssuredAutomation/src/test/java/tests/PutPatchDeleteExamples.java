package tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PutPatchDeleteExamples {

	@Test
	public void testPut() {
		JSONObject request = new JSONObject();
		// Map<String, Object> payload = new HashMap<String, Object>();
		request.put("title", "API Testing");
		request.put("body", "Learning Rest-Assured");
		request.put("userId", 10);

		given().contentType(ContentType.JSON).body(request.toJSONString()).when()
				.put("https://jsonplaceholder.typicode.com/posts/1").then().statusCode(200).log().all()
				.body("title", equalTo("API Testing")).body("userId", equalTo(10));
	}

	
	
	@Test
	public void testPatch() {
		JSONObject request = new JSONObject();
		// Map<String, Object> payload = new HashMap<String, Object>();
		request.put("title", "API Testing");
		request.put("body", "Learning Rest-Assured testing");
		request.put("userId", 11);

		given().contentType(ContentType.JSON).body(request.toJSONString()).when()
				.patch("https://jsonplaceholder.typicode.com/posts/1").then().statusCode(200).log().all()
				.body("title", equalTo("API Testing")).body("userId", equalTo(11));
	}
}