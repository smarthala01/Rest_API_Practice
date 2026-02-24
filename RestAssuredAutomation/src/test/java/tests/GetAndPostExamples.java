package tests;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

public class GetAndPostExamples {
	
	@Test
	public void testGet() {
		
		baseURI="https://jsonplaceholder.org/";
		given().
		get("users?id=1").
		then().
		statusCode(200).body("login.username", equalTo("johndoe"));
		
	}
	
	@Test
	public void testPost() {
		
		
	//	Map<String, Object> map= new HashMap<String, Object>();
		
		//map.put("name", "Siri");
	//	map.put("id", 1);
	//	System.out.println(map);
		
		JSONObject request= new JSONObject();
		// Map<String, Object> payload = new HashMap<String, Object>();
		 request.put("title", "API Testing");
		 request.put("body", "Learning Rest-Assured");
		 request.put("userId", 10);

	        given()
	            .contentType(ContentType.JSON)
	            .body(request.toJSONString())
	        .when()
	            .post("https://jsonplaceholder.typicode.com/posts")
	        .then()
	            .statusCode(201)
	            .log().all()
	            .body("title", equalTo("API Testing"))
	            .body("userId", equalTo(10));

	        
		
	}
	
	
	
	

}
