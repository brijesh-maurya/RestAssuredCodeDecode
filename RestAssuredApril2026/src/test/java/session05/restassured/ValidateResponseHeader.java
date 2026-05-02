package session05.restassured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateResponseHeader {
	
	String baseurl = "https://reqres.in";
	
	String endPoint = "/api/users/2";
	
	String apiKey = "reqres_2ccd1b358c554732aaae1a46b765371b";
	
	int expectedStatusCode = 200;
	
	String expectedStatusLine = "HTTP/1.1 200 OK";
	
	String expectedContentType = "application/json; charset=utf-80";
	
	
	@Test
	public void getSingleUser() {
		
		//Get Request Specification
		RequestSpecification reqSpec =  RestAssured.given();
		
		
		//Specify base uri
		reqSpec.baseUri(baseurl);
		reqSpec.basePath(endPoint);
		reqSpec.header("x-api-key", apiKey);
		
		//create get request
		Response res = reqSpec.get();
		
		//System.out.println(res);
		
		//Validate Response Header
		
		String actualContentType = res.getHeader("Content-Type");
		
		String connection = res.getHeader("Connection");
		
		System.out.println("Value of content Type: " + actualContentType);
		
		System.out.println("Value of connection Type: " + connection);
		
		
		//read all the response header attributes/keys and print their values
		Headers headersList = res.getHeaders();
		
		for(Header header: headersList) {
			
			System.out.println(header.getName() + " : " + header.getValue());
		
		}
		
		//validate response headers content type
		Assert.assertEquals(actualContentType, expectedContentType, "Header content type mismatch");
		
		
		
	}
	

}
