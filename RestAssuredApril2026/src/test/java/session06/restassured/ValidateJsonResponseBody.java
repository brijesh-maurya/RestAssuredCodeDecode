package session06.restassured;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class ValidateJsonResponseBody {
	
	String apiKey = "reqres_2ccd1b358c554732aaae1a46b765371b";
	
	String baseUri = "https://reqres.in";
	
	String endPoint = "/api/users?page=2";
	
	String abc = "";
	
	//String expectedFirstName = "Brijesh";
	
	String expectedFirstName = "Emma"; 
	
	
	@Test
	public void userListResponseBody() {
		
		RequestSpecification reqSpec = RestAssured.given();
		
		reqSpec.baseUri(baseUri);
		reqSpec.basePath(endPoint);
		reqSpec.header("x-api-key", apiKey);
		
		Response res = reqSpec.get();
		
		ResponseBody resBody =  res.getBody();
		
		String resString = resBody.asString();
		
		System.out.println("Response Body is: " + resString);
		
		//Assert.assertEquals(resString.contains(expectedFirstName), true, "Check for presenae of Charles: " ); 
		
		//get json path view of response body
		
		JsonPath jsView = resBody.jsonPath();
		
		
		//x.data[3].first_name
		String actualFirstname = jsView.get("data[2].first_name");
		
		Assert.assertEquals(actualFirstname, expectedFirstName, "Incorrect first name: ");
		
	}
	
	
	
	

}
