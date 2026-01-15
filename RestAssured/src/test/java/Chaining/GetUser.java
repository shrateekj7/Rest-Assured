package Chaining;
import static io.restassured.RestAssured.given;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class GetUser {

	    @Test
	    void test_getUser(ITestContext context)
	    {
	       // int id=(Integer) context.getAttribute("user_id");  // for test level
	        int id=(Integer) context.getSuite().getAttribute("user_id");  // for suite level

	        String bearerToken="c35e10e748c6f113775527bcef204e9929b4c9f4b995a8ee253eec46aed57b06";
	        
	        given()
	                .headers("Authorization", "Bearer "+bearerToken)
	                .pathParam("id",id)
	        .when()
	                .get("https://gorest.co.in/public/v2/users/{id}")
	        .then()
	                .statusCode(200)
	                .log().all();
	    }
	}

