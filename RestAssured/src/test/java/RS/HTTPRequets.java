package RS;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.testng.annotations.Test;
/*
given()
content type, set cookies, add auth, add param, set headers info etc...

when()
get, post, put, delete

then()
validate status code, extract response, extract headers cookies & response body....
*/
public class HTTPRequets {

	int id;
	
//	@Test(priority=1)
//	void getUsers() {
//			
//		given()
//		.when().get("https://reqres.in/api/users?page=2") 
//		. then().statusCode(200)
//		.body("page", equalTo(2))
//		.log().all();
//		
//	}
	@Test(priority=2)
	void createUser() {
		
		{
			HashMap hm= new HashMap();
			hm.put("username","shreza");
			hm.put("email", "shreza@yopmail.com");
			hm.put( "password", "Test@123");
			
			id=given().contentType("application/json").body(hm)
			.when().post("https://reqres.in/api/register").jsonPath().getInt("id");
			//.then().statusCode(200).log().all();
			
			/*1) given().contentType("application/json")
			Sets the request Content-Type header to application/json.
			It tells the server that you are sending JSON data.
			2) .body(hm)
			hm is a HashMap containing your request data.
			RestAssured automatically converts the HashMap → JSON.
			3) .jsonPath().getInt("id")
			Extracts the value of the "id" field from the response JSON.
			Converts it into an integer.
			Assigns it to the variable id.*/
			
		}
	}

	@Test(priority=3, dependsOnMethods = {"createUser"})
	void updateUser() {
		{
			HashMap hm= new HashMap(); 
			hm.put("username","shrezajohns");
			hm.put("email", "shrezaj@yopmail.com");
			hm.put( "password", "Test@1234");
			
			given().contentType("application/json").body(hm)
			.when().put("https://reqres.in/api/users/"+id)
			 .then().statusCode(200).log().all();
			/*
			1) given().contentType("application/json")
			Sets request header Content-Type: application/json
			Informs the server you are sending JSON data.
			2) .body(hm)
			Adds the JSON body created from the HashMap.
			3) .when().put("https://reqres.in/api/users/" + id)
			Sends a PUT request.
			This is typically used to update an existing user.
			You are updating the user with the specific id.			
			 */
			}
	}
	
	@Test(priority=4)
	void deleteUser() {
		{
			
			given()
			.when().delete("https://reqres.in/api/users/"+id)
			 .then().statusCode(204).log().all();
			
			}
	}
}
