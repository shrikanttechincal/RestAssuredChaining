package c1;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CreateUser {
	@Test
	void test_createUser(ITestContext context) {
 Faker faker=new Faker();
 JSONObject data=new  JSONObject();
 data.put("name",faker.name().fullName());
 data.put("gender","Male");
 data.put("email",faker.internet().emailAddress());
 data.put("status","inactive");
 
 String bearerToken="d857021a2a906323beeb90c61e4830077ed75ed7c0b138345758d901956a618d";
 
 int id=given().
		 headers("Authorization","Bearer "+bearerToken)
		 .contentType("application/json")
	     .body(data.toString())
		 .when().post("https://gorest.co.in/public/v2/users")
		 .jsonPath().getInt("id");
 System.out.print("create user id is" +id);
 context.getSuite().setAttribute("user_id", id);
	}
 
	
}
