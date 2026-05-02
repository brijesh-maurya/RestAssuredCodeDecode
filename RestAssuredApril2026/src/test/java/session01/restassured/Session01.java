package session01.restassured;

import org.testng.annotations.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Session01 {

	// https://reqres.in/api/users/2

	@Test
	public void testCase01() {

		String apiKey = "reqres_2ccd1b358c554732aaae1a46b765371b";

		Response res =	RestAssured.given()
						.headers("x-api-key", apiKey)
						.get("https://reqres.in/api/users/2");

		System.out.println(res.asString());
		
		System.out.println(res.getStatusCode());
	}

}
