package c1;


import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import static io.restassured.RestAssured.*;

public class GetUser {
	@Test
	void testGetUser(ITestContext context) {
		 
		 String bearerToken="d857021a2a906323beeb90c61e4830077ed75ed7c0b138345758d901956a618d";
		 int id= (Integer) context.getSuite().getAttribute("user_id");
		
		given().
				 headers("Authorization","Bearer "+bearerToken)
				 .pathParam("id", id)
				 .when().get("https://gorest.co.in/public/v2/users/{id}")
				 .then().statusCode(200).log().all();			
		
			}
}
