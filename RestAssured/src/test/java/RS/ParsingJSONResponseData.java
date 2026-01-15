package RS;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ParsingJSONResponseData {
	
	@Test(priority=1)
	void gettingResponse() {
		
		//Approach 1
		given()
		.contentType(ContentType.JSON)
		
		.when()
		.get("http://localhost:3000/book")
		
		.then()
		.statusCode(200)
		.header("Content-Type", "application/json")
		.body("book[3].title", equalTo("The Lord of the Rings")); 
		
		
	}
	@Test(priority=2)
	void getResponseInVariable() {
		//Approach2
				Response res= given()
				.contentType(ContentType.JSON)

				.when()
				.get("http://localhost:3000/book");

				Assert.assertEquals(res.getStatusCode(),200); //validation 1
				Assert.assertEquals(res.header("Content-Type"), "application/json");
				String bookname=res.jsonPath().get("book[3].title").toString();
				Assert.assertEquals(bookname,"The Lord of the Rings");
				
		//In order to fetch any value from response of key randomly without following any order we use json object class
		JSONObject jo=new JSONObject(res.toString()); 
		//here res is in response type, first we need to convert it into string and then pass it in json object type
		
		//search title of book in json
		boolean status=false;

		for(int i=0; i<jo.getJSONArray("book").length();i++)
		{
		    String bookTitle=jo.getJSONArray("book").getJSONObject(i).get("title").toString();
		    
		    if(bookTitle.equals("The Lord of the Rings"))
		    {
		        status=true;
		        break;
		    }
		}

		Assert.assertEquals(status,true);
		
		//validate total price of books
		double totalprice=0;
		for(int i=0; i<jo.getJSONArray("book").length();i++)
		{
		    String price=jo.getJSONArray("book").getJSONObject(i).get("price").toString();
		    totalprice=totalprice+Double.parseDouble(price);
		}

		System.out.println("total price of books is:"+ totalprice);
		Assert.assertEquals(totalprice,53.92);
	}

}
