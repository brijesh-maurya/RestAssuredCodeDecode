package session12.restassured;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class DeserilizationJson {
	
	String apiKey = "reqres_2ccd1b358c554732aaae1a46b765371b";
	
	String baseUri = "https://reqres.in";
	
	String basepath = "/api/products";

	
	@Test
	
	public void createuser() {
		
		JSONObject js = new JSONObject();
		
		/*
		js.put("first_name", "Test");
		js.put("last_name", "Userone");
		js.put("email", "test.bluth@reqres.in");
		js.put("avatar", "https://reqres.in/img/faces/1-image.jpg");
		
		*/
		
		js.put("name", "test");
		js.put("color", "53B0AB");
		js.put("pantone_value", "15-5217");
		js.put("year", "1992");
		 
		RequestSpecification reqspec = RestAssured.given();
		
		
		reqspec.baseUri(baseUri);
		reqspec.basePath(basepath);
		reqspec.header("x-api-key", apiKey);
		
		Response res = reqspec.contentType(ContentType.JSON).body(js.toJSONString()).post();
		
		ResponseBody resbody = res.getBody();
		
		System.out.println(resbody.asString());
		
		//Deserialize resposnseBody i.e. json response body to class object
		
		//class <T> is a generic form of any class of type T which is also referred to as template class 
		
		JSONPostRequestResponse resclass = resbody.as(JSONPostRequestResponse.class);
			
		}
		
		
		
	}
	
	
	
	


