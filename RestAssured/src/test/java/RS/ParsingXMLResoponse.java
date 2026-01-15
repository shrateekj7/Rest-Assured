package RS;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
public class ParsingXMLResoponse {

	@Test
	void testXMLResponse()
	{
	    //Approach1
	    given()

	    .when()
	    .get("http://restapi.adequateshop.com/api/Traveler?page=1")
	    
	    .then()
	    .statusCode(200)
	    .header("Content-Type", "application/xml; charset=utf-8")
	    .body("TravelerinformationResponse.page", equalTo("1"))
	    .body("TravelerinformationResponse.Travelers.Travelerinformation[0].name", equalTo("Vijay Bharath"));
	}
	
	void gettingXMLResponseInVarible() {
		//Approach2
		Response res=given()

		.when()
		.get("http://restapi.adequateshop.com/api/Traveler?page=1");

		Assert.assertEquals(res.getStatusCode(), 200);
		Assert.assertEquals(res.header("Content-Type"), "application/xml; charset=utf-8");

		String pageNo=res.xmlPath().get("TravelerinformationResponse.page").toString();
		Assert.assertEquals(pageNo, "1");

		String travelName=res.xmlPath().get("TravelerinformationResponse.Travelers.Travelerinformation[0].name").toString();
		Assert.assertEquals(travelName, "Vijay Bharath Reddy");
	}
	
	
	void validatingXMLResponse() {
		//Approach 3
		Response res=given()
				
		.when().get("http://restapi.adequateshop.com/api/Traveler?page=1");

		XmlPath xmlObj = new XmlPath(res.asString()); //when you have to convert data into string, then we use toString method
		//when you have to convert entire response into string, then we use asString method

		//verify total number of travelers
		List<String> travellers = xmlObj.getList("TravelerinformationResponse.travelers.Travelerinformation");
		Assert.assertEquals(travellers.size(),10);

		//verify traveler name is present in response
		List<String> traveller_names = xmlObj.getList("TravelerinformationResponse.travelers.Travelerinformation.name");

		boolean status=false;
		for(String travellername:traveller_names)
		{
		   if(travellername.equals("Vijay Bharath Reddy"))
		    {
		        status=true;
		        break;
		    }
		}

		Assert.assertEquals(status,true);
	}
	
}
