package Chaining;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;
import org.testng.ITestContext;

import com.github.javafaker.Faker;

public class UpdateUser {

	void test_updateUser(ITestContext context) {

		Faker faker = new Faker();
		
		JSONObject data = new JSONObject();
		
		data.put("name,",faker.name().fullName());
		data.put("gender", "Female");
		data.put("email",faker.internet().emailAddress());
		data.put("status", "active");

		String bearerToken="5e8f1296c4efc56fc7a2bc5f70ff91e124c57eacf59f6f2fad83916ece8df818";
		
        //int id=(Integer) context.getAttribute("user_id");  
        int id=(Integer) context.getSuite().getAttribute("user_id");  // for suite level


		given()
		        .headers("Authorization", "Bearer " + bearerToken)
		        .contentType("application/json")
		        .pathParam("id",id)
		        .body(data.toString())

		.when()
		        .put("https://gorest.co.in/public/v2/users/{id}")
		
		.then().statusCode(200).log().all();
	}
	}
