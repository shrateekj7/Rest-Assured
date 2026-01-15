package RS;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializationAndDeserialization {

	//POJO to json : serialization
	@Test
	void convertPojo2Json() throws JsonProcessingException
	{
	    //created java object using pojo class
	    StudentPojo stupojo = new StudentPojo(); //pojo

	    stupojo.setName("Scott");
	    stupojo.setLocation("France");
	    stupojo.setPhone("123456");
	    String coursesArr[] = {"C", "C++"};
	    stupojo.setCourses(coursesArr);

	    //convert java object ---> json object (serilization)
	    ObjectMapper objMapper = new ObjectMapper();

	    String jsonData = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(stupojo);
	    System.out.println(jsonData);
	}
	
	//Json ---> Pojo (De-Serilization)
	@Test
	void convertJson2Pojo() throws JsonProcessingException
	{

	    String jsonData = "{\r\n"
	    		+ "  \"id\" : null,\r\n"
	    		+ "  \"name\" : \"Scott\",\r\n"
	    		+ "  \"location\" : \"France\",\r\n"
	    		+ "  \"phone\" : \"123456\",\r\n"
	    		+ "  \"courses\" : [ \"C\", \"C++\" ]\r\n"
	    		+ "}";

	    //convert json data ---> Pojo object

	    ObjectMapper objMapper = new ObjectMapper();

	    StudentPojo stupojo = objMapper.readValue(jsonData, StudentPojo.class);

	    System.out.println("Name:" + stupojo.getName());
	    System.out.println("Location:" + stupojo.getLocation());
	    System.out.println("Phone:" + stupojo.getPhone());
	    System.out.println("Course 1:" + stupojo.getCourses()[0]);
	    System.out.println("Course 2:" + stupojo.getCourses()[1]);
	}
}
