package RS;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
public class JSONSchemaValidation {
	

	    @Test
	    void jsonschemavalidation()

	    {
	        given()
	        .when()
	            .get("http://localhost:3000/book")
	        .then()
	            .assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("JSONSchema.json"));
	    }

	}


