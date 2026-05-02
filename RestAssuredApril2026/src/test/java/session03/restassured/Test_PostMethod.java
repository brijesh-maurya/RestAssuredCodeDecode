package session03.restassured;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Test_PostMethod {
	
	String apiKey = "reqres_2ccd1b358c554732aaae1a46b765371b";
	
	String postUrl = "https://reqres.in/api/register";
	
	@Test
	public void test03() {
		
		JSONObject js = new JSONObject();
		
		js.put("email", "bri.holt@reqres.in");
		js.put("password", "panna");
		
		RestAssured.given()
					.headers("x-api-key", "apiKey")
					.header("Content-Type", "application/json")
					.contentType(ContentType.JSON)
					.log().all()
					.body(js.toJSONString())
					.when().post(postUrl)
					.then().statusCode(201).log().all();
		
		
	}
	
	
	

}
