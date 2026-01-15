package RS;
import static io.restassured.RestAssured.given;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Cookies {

	@Test(priority=1)
	void testCookies() {
		given()
		
		.when().get("https://www.google.com")
		
		.then()
		.cookie("AEC","AaJma5sl6hn8jcf2QY9P39AKFszHoGN0ZLyphN_6KUnDzOhaA6oJIjoLl9Q") 
		//here everytime we hit the api, the cookie will change which indicates dynamic cookies
		.log().all();
	}
	
	@Test(priority =2)
	void getCookiesInfo() {
		Response res=given()
		
		.when().get("https://www.google.com");
		
		//get single cookie
		String single_cookie = res.getCookie("NID");
		System.out.println("Value of cookie is : "+ single_cookie);
		
		//get all cookies
		Map<String,String> cookie_values = res.getCookies();
		
		for(String k: cookie_values.keySet()) {
			String cv = res.getCookie(k);
			System.out.println(k + "   " + cv);
		}
	}
}
