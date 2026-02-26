package c1;

import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class DeleteUser {
	@Test
	void testDeleteUser(ITestContext context) {
		 
		 String bearerToken="d857021a2a906323beeb90c61e4830077ed75ed7c0b138345758d901956a618d";
		 int id= (Integer) context.getSuite().getAttribute("user_id");
		given().
				 headers("Authorization","Bearer "+bearerToken)
				 .pathParam("id", id)
				 .when().delete("https://gorest.co.in/public/v2/users/{id}")
				 .then().statusCode(204).log().all();			
			}
}
