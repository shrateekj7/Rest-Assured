package RS;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class Logging {

	@Test(priority=1)
	void testLogs() {

		given()
		
		.when().get("https://reqres.in/api/users")
		
		//.then().log().body(); // prints only response body
		//.then().log().cookies(); //prints only cookies
		//.then().log().headers(); //prints only headers
		.then().log().all(); //prints all logs
		
	}
}
