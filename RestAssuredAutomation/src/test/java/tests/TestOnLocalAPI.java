package tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class TestOnLocalAPI {

//	@Test
	public void get() {
		baseURI="http://localhost:3000";
		
		given().get("/users").then().statusCode(200).log().all();
	}
	
	
//	@Test
	public void post() {
		
		JSONObject req= new JSONObject();
		req.put("id", 3);
		req.put("name", "SIri");
		req.put("email", "mart123@test.com");
		req.put("role", "user");
		
		baseURI="http://localhost:3000";
		given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(req.toJSONString())
		.when()
		.post("/users")
				.then()
				.statusCode(201);
	}
	//@Test
	public void put() {
		
		JSONObject req= new JSONObject();
		req.put("id", 2);
		req.put("name", "Kutti");
		req.put("email", "martaa123@test.com");
		req.put("role", "user");
		
		baseURI="http://localhost:3000";
		given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(req.toJSONString())
		.when()
		.put("/users/2")
				.then()
				.statusCode(200);
	}
//	@Test
	public void patch() {
		JSONObject req= new JSONObject();
		req.put("email", "abc123@test.com");
		baseURI="http://localhost:3000";
		given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(req.toJSONString())
		.when()
		.patch("/users/2")
				.then()
				.statusCode(200);
	}
	
	@Test
	public void delete() {
		baseURI="http://localhost:3000";
		
		when().delete("/users/1").then().statusCode(200);
	}
}
