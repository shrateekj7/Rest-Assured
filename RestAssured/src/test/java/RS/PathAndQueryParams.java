package RS;
import static io.restassured.RestAssured.given;



public class PathAndQueryParams {

	void testQueryAndPathParams() {
		
		given().pathParam("pathpm", "users") //path parameter
		.queryParam("page", 2) //query parameter
		.queryParam("id", 5)  //query parameter
		
		.when().get("https://www.reqres.in/api/{pathpm}") //it will take query parameter automatically
		
		.then().statusCode(200).log().all();
		
	}
}
