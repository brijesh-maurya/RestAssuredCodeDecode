package session07.restassured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;



public class QueryParameterDemo {
	
	
	String apiKey = "reqres_2ccd1b358c554732aaae1a46b765371b";
	
	String queryParm = "?page=2";
	
	String baseUri = "https://reqres.in";
	
	String pathParam = "/api/users";
	
	String expectedfirstname = "Byrons";
	
	@Test
	public void filterData() {
		
		RequestSpecification reqspec =  RestAssured.given();
		
		reqspec.baseUri(baseUri);
		reqspec.basePath(pathParam);
		reqspec.queryParam("page", 2).queryParam("id", 10);
		reqspec.header("x-api-key", apiKey).log().all();
		
		Response res =  reqspec.get();
		
		String resBody = res.getBody().asString();
		
		System.out.println("Response Body: " + resBody);
		
		JsonPath jsonPathView = res.jsonPath();
		
		
		//get first Name
		//x.data[3].first_name
		String actualfirstname = jsonPathView.get("data.first_name");
		
		Assert.assertEquals(actualfirstname, expectedfirstname, "Verify First Name: ");
		
		
		
		
		
	
		
		
		
		
	}

}
