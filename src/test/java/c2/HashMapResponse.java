package c2;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import static io.restassured.RestAssured.*;
import org.json.JSONObject;
import org.testng.annotations.Test;

public class HashMapResponse {

	@Test
	void testPostUsingHashmap() {
		HashMap data =new HashMap();
		data.put("name","shri");
		data.put("location","kandivali");
		data.put("phone","09875637");
		String coursearr[]= {"c","c++"};
		data.put("courses", coursearr);
		
		given().
		contentType("application/json")
		.body(data)
		.when().post("http://localhost:3000/students")
		.then().statusCode(201).body("name",equalTo("shri"))
		.body("location",equalTo("kandivali"))
		.body("courses[0]",equalTo("c")).log().all();
		
		
	}
}
