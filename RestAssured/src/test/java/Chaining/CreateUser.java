package Chaining;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class CreateUser {

	
	@Test
	void test_createUser(ITestContext context) {
		
		Faker faker = new Faker();
		
		JSONObject data = new JSONObject();
		
		data.put("name,",faker.name().fullName());
		data.put("gender", "Male");
		data.put("email",faker.internet().emailAddress());
		data.put("status", "inactive");

		String bearerToken="5e8f1296c4efc56fc7a2bc5f70ff91e124c57eacf59f6f2fad83916ece8df818";
		
		int id = given()
		        .headers("Authorization", "Bearer " + bearerToken)
		        .contentType("application/json")
		        .body(data.toString())

		.when()
		        .post("https://gorest.co.in/public/v2/users")
		        .jsonPath().getInt("id");
		
		System.out.println("Generated id is: "+ id);
		
		//context.setAttribute("user_id", id); // this will be available only at test level
		context.getSuite().setAttribute("user_id", id); // this will be available only at suite level

	}
}
