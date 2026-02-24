package tests;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;
public class JSONSchemaValidator {

	
	
	@Test
	public void get() {
		baseURI="http://localhost:3000";
		
		given()
		.get("/posts?id=2")
		.then()
		.assertThat().body(matchesJsonSchemaInClasspath("schemas.json"))
		.statusCode(200);
	}
	
	
	
}
