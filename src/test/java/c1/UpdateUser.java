package c1;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class UpdateUser {
		@Test
		void test_updateUser(ITestContext context) {
	 Faker faker=new Faker();
	 JSONObject data=new  JSONObject();
	 
	 
	 data.put("name",faker.name().fullName());
	 data.put("gender","Female");
	 data.put("email",faker.internet().emailAddress());
	 data.put("status","active");
	 
	 String bearerToken="d857021a2a906323beeb90c61e4830077ed75ed7c0b138345758d901956a618d";
	 int id= (Integer) context.getSuite().getAttribute("user_id");
	 given().
			 headers("Authorization","Bearer "+bearerToken)
			 .pathParam("id", id)
			 .contentType("application/json")
		     .body(data.toString())
			 .when().put("https://gorest.co.in/public/v2/users/{id}").then().statusCode(200).log().all();
		}
	 
		
	}
