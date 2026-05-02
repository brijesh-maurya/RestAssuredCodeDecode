package session08.restassured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Authorization {
	
	String apiKey = "";
	
	String baseUri = "https://postman-echo.com/";
	
	String basePath = "/basic-auth";
	
	@Test (enabled = false)
	public void BasicAuth() {
		
		RequestSpecification reqspec = RestAssured.given();
		
		reqspec.baseUri(baseUri);
		reqspec.basePath(basePath);
		reqspec.auth().basic("postman", "password");
		
		Response res = reqspec.get();
		
		System.out.println("Response Status code: " + res.statusLine());
		
		/*
		Basic auth is of two types one is preemptive and second is non-preemptive, by default it is always 
		non-preemptive 
			non-preemptive basic auth =	reqspec.auth().basic("postman", "password");
			preemptive basic auth =		reqspec.auth().preemptive().basic("postman", "password"); 
		
		*/
		
	}
	
	@Test (enabled = true)
	public void digestAuth() {
		
		RequestSpecification reqspec = RestAssured.given();
		
		String digestbaseuri = "https://httpbin.org";
		
		String digestbasepath = "/digest-auth/undefined/brijesh/brijesh";
		
		String digestusername = "brijesh";
		
		String digestpassword = "brijesh";
		
		reqspec.baseUri(digestbaseuri);
		reqspec.basePath(digestbasepath);
		reqspec.auth().digest(digestusername, digestpassword);
		
		
		Response res = reqspec.get();
		
		//Assert.assertEquals(false, null);
		
		System.out.println("Response status: " + res.statusLine());
		System.out.println("Response body: " + res.body().asString());
		
		
		
	}
	
	
	

}
