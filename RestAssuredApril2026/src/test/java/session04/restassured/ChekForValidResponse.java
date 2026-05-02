package session04.restassured;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;


public class ChekForValidResponse {
	
	String url = "https://reqres.in/api/users/2";
	
	String apiKey = "reqres_2ccd1b358c554732aaae1a46b765371b";
	
	int expectedStatusCode = 200;
	
	String expectedStatusLine = "HTTP/1.1 200 OK";
	
	@Test(enabled = false)
	public void getSingleUser() {
		
		
		
		RequestSpecification reuestSpec = given();
		
		reuestSpec.headers("x-api-key", apiKey);
		
		//reuestSpec.log().all();
		
		Response res = reuestSpec.get(url);
		
		
		
		int actualStatusCode = res.getStatusCode();
		
		//int expectedStatusCode = 200;
		
		Assert.assertEquals(actualStatusCode, expectedStatusCode, "Correct status code received is: ");
		
		String actualStatusLine = res.getStatusLine();
		
		//System.out.println(actualStatusLine);
		
		String expectedStatusLine = "HTTP/1.1 200 OK";
		
		Assert.assertEquals(actualStatusLine, expectedStatusLine, "Incorrect status line received is: ");
		
		
		
		
	}
	
@Test(enabled = false)
public void getSingleUserUsingvalidatableResponse() {
		
		
		
		RequestSpecification reuestSpec = given();
		
		reuestSpec.headers("x-api-key", apiKey);
		
		//reuestSpec.log().all();
		
		Response res = reuestSpec.get(url);
		
		
		ValidatableResponse validateRes = res.then();
		
		validateRes.statusCode(expectedStatusCode);
		
		validateRes.statusLine(expectedStatusLine);
		
		//
		/*
		int actualStatusCode = res.getStatusCode();
		
		int expectedStatusCode = 200;
		
		Assert.assertEquals(actualStatusCode, expectedStatusCode, "Correct status code received is: ");
		
		String actualStatusLine = res.getStatusLine();
		
		//System.out.println(actualStatusLine);
		
		String expectedStatusLine = "HTTP/1.1 200 OK";
		
		Assert.assertEquals(actualStatusLine, expectedStatusLine, "Incorrect status line received is: ");
		
		*/
	}


@Test
public void getSingleUserUsingBDDStyle() {
	
	
	given()
			.headers("x-api-key", apiKey)
	
	.when()
			.get(url)
	
	.then()
			.statusCode(expectedStatusCode)
			.statusLine(expectedStatusLine);
	
	
	
		
	
	
}


	
	

}
