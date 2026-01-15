package RS;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.matcher.RestAssuredMatchers;

public class XMLSchemaValidation {
	
	    @Test
	    void xmlschemavalidation()

	    {
	        given()
	        .when()
	            .get("http://localhost:3000/book")
	        .then()
	            .assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("XSD.xsd"));
	    }

}
