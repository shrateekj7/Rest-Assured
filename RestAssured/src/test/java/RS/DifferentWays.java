package RS;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class DifferentWays {

	@Test(priority=1)
	//post request using hashmap
	void testPostusingHashmap() {
		
		// json-server Data.json : add this in cmd prompt to get localhost
		
		HashMap hm=new HashMap();
		hm.put("id", "4");
		hm.put("name", "Frank");
		hm.put("location", "Ontario");
		hm.put("phone", "9874563210");
		String courseArr[]= {"PM","RS"};
		hm.put("courses", courseArr);
		
		given().contentType("application/json").body(hm)
		
		.when().post("http://localhost:3000")
		
		.then().statusCode(201)
		.body("id", equalTo("4"))
		.body("name", equalTo("Frank"))
		.body("location", equalTo("Ontario"))
		.body("phone", equalTo("9874563210"))
		.body("courses[0]", equalTo("PM"))
		.body("courses[1]", equalTo("RS"))
		.header("Content-Type", "application/json; charset=utf-8")
		.log().all();


	}
	@Test(priority=2)
	//post request using org.json library
	void testPostusingJsonLibrary() {
		//add json dependency
		
		JSONObject data=new JSONObject();
		data.put("id", "4");
		data.put("name", "Frank");
		data.put("location", "Ontario");
		data.put("phone", "9874563210");
		String coursearr[]= {"PM","RS"};
		data.put("courses", coursearr);
		
		given().contentType("application/json").body(data.toString()) //need to convert first
		
		.when().post("http://localhost:3000")
		
		.then().statusCode(201)
		.body("id", equalTo("4"))
		.body("name", equalTo("Frank"))
		.body("location", equalTo("Ontario"))
		.body("phone", equalTo("9874563210"))
		.body("courses[0]", equalTo("PM"))
		.body("courses[1]", equalTo("RS"))
		.header("Content-Type", "application/json; charset=utf-8")
		.log().all();
	}
	@Test(priority=3)
	//post request using POJO
	void testPostusingPOJO() {
		//create object of pojo class
		Pojo_class pj =new Pojo_class();
		pj.setId("4");
		pj.setName("Frank");
		pj.setLocation("Ontario");
		pj.setPhone("9874563210");
		String pjarr[]= {"PM","RS"};
		pj.setCourses(pjarr);
		
		given().contentType("application/json").body(pj) 
		
		.when().post("http://localhost:3000")
		
		.then().statusCode(201)
		.body("id", equalTo("4"))
		.body("name", equalTo("Frank"))
		.body("location", equalTo("Ontario"))
		.body("phone", equalTo("9874563210"))
		.body("courses[0]", equalTo("PM"))
		.body("courses[1]", equalTo("RS"))
		.header("Content-Type", "application/json; charset=utf-8")
		.log().all();
	}
	
	@Test(priority=4)
	//post request using external json file
	void testPostusingexternaljson() throws FileNotFoundException {
		
		File f = new File(".\\body.json");
		FileReader fr =new FileReader(f);
		JSONTokener jt= new JSONTokener(fr);
		JSONObject data=new JSONObject();
		
		given().contentType("application/json").body(data.toString())
		
		.when().post("http://localhost:3000")
		
		.then().statusCode(201)
		.body("id", equalTo("4"))
		.body("name", equalTo("Frank"))
		.body("location", equalTo("Ontario"))
		.body("phone", equalTo("9874563210"))
		.body("courses[0]", equalTo("PM"))
		.body("courses[1]", equalTo("RS"))
		.header("Content-Type", "application/json; charset=utf-8")
		.log().all();
	}
	//deleting student record
	@Test(priority=5)
	void testDelete()
	{
	    given()

	    .when()
	        .delete("http://localhost:3000/4")

	    .then()
	        .statusCode(200);
	}
}
