package session03.restassured;

import org.testng.annotations.Test;

import  static io.restassured.RestAssured.*;
import  io.restassured.response.Response;
import junit.framework.Assert;

public class Test_GetMethod {
	
	String apiKey = "reqres_2ccd1b358c554732aaae1a46b765371b";
	
	String getUrl = "https://reqres.in/api/users/2";
	
	//String baseUri = "https://reqres.in/api";
	
	int expectedStatusCode = 200;

	@Test(enabled = false)
	public void test01() {
		
		Response res = given()
					.headers("x-api-key", apiKey)
					.get(getUrl);
		
		System.out.println("Ststus code is: " + res.getStatusCode());
		System.out.println("Response Time is: " + res.getTime());
		System.out.println("Response body is: " + res.getBody().asString());
		System.out.println("Response header is: " + res.getHeaders());
	
		int actualStatusCode = res.getStatusCode();
		
		Assert.assertEquals(expectedStatusCode, actualStatusCode);
		
	}
	
	
	@Test
	public void test02() {
		
		

		
		String baseUrl = "https://reqres.in/api/users";
					given()
					.queryParam("page", "2")
					.headers("x-api-key", apiKey)
					.when().get(baseUrl)
					.then()
					.statusCode(200);
		
		
	}
	
	
	
	
	
	
	
	

}
