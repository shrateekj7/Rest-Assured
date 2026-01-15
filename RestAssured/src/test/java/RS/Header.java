package RS;
import static io.restassured.RestAssured.given;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.Headers;
import io.restassured.response.Response;
public class Header {

	
	@Test(priority=1)
	void testHeaders() {

		given()
		
		.when().get("https://www.google.com")
		
		.then()
		.header("Content-Type", "text/html; charset=ISO-8859-1")
		.and()
		.header("Content-Encoding", "gzip");
		
	}
	
	@Test(priority=2)
	void getHeaders() {

		Response res= given()
		
		.when().get("https://www.google.com");
		
		//get single header
		String hv=res.getHeader("Content-Type");
		System.out.println("Value of Content type header is : "+hv);
		
		//get all headers
		Headers headers=res.getHeaders();
		
		for(io.restassured.http.Header h:headers) 
		{
			System.out.println(h.getName() + "  "+h.getValue());
		}
	}
}

