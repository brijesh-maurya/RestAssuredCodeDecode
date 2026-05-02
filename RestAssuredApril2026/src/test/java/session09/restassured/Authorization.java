package session09.restassured;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Authorization {
	
	
	String bearartoken = "Bearer ba62404c18511ce6886b64b0605e809e133c5efc8f0933a75c6869fea4d75c33";
	
	String baseuri = "https://gorest.co.in";
	
	String basepath = "/public/v2/users";
	
	
	@Test
	public void BeararToken() {
		
		JSONObject reqpayload = new JSONObject();
		
		reqpayload.put("name", "brijesh");
		reqpayload.put("gender", "Male");
		reqpayload.put("email", "brij@gmail.com");
		reqpayload.put("status", "Active");
		
		RequestSpecification reqspec = RestAssured.given();
		
		reqspec.baseUri(baseuri);
		reqspec.basePath(basepath);
		reqspec.headers("Authorization", bearartoken)
				.contentType(ContentType.JSON)
				.body(reqpayload.toJSONString());
		
		Response res = reqspec.post();
		
		System.out.println("Response Status Line: " + res.getStatusLine());
		
		System.out.println("Response Body: " + res.body().asString());
		
		
	}

}
