package RS;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;

import org.testng.annotations.Test;
public class FileUploadAndDownload {

	@Test
	void singleFileUpload() {
		
	    // 1. Define the file path
	    File myfile = new File("C:\\AutomationPractice\\Test1.txt");

	    given()
	    .multiPart("file", myfile) // 2. Attach the file using multiPart() this represents form-data from postman
	    .contentType("multiplepart/form-data")
	    
	    .when()
	    .post("http://localhost:8080/uploadFile") // 3. Send a POST request to the upload endpoint
	    
	    .then()
	        .statusCode(200)
	        .body("fileName", equalTo("Test1.txt"))
	        .log().all();
	}
	
	@Test
	void multipleFilesUpload()
	{
	    // 1. Define File Objects for each file
	    File myfile1=new File("C:\\AutomationPractice\\Test1.txt");
	    File myfile2=new File("C:\\AutomationPractice\\Test2.txt");

	    given()
	        // 2. Use multiPart() for each file, often with the SAME control name
	        .multiPart("files",myfile1) 
	        .multiPart("files",myfile2)
	        .contentType("multipart/form-data") // Explicitly set content type (optional but good practice)

	    .when()
	        // 3. Post to the multiple file upload endpoint
	        .post("http://localhost:8080/uploadMultipleFiles")

	    .then()
	        // 4. Validate the response
	        .statusCode(200)
	        // Assuming the response is a JSON array of file details
	        .body("[0].fileName", equalTo("Test1.txt")) 
	        .body("[1].fileName", equalTo("Test2.txt"))
	        .log().all();
	}
	
	@Test
	void multipleFilesUploadwithArray() // this approach won't work for all type of apis
	{

	    File myfile1=new File("C:\\AutomationPractice\\Test1.txt");
	    File myfile2=new File("C:\\AutomationPractice\\Test2.txt");

	    File filearr [] = {myfile1,myfile2};

	    given()
	        .multiPart("files",filearr)
	        .contentType("multipart/form-data")

	    .when()
	        .post("http://localhost:8080/uploadMultipleFiles")

	    .then()
	        .statusCode(200)
	        .body("[0].fileName", equalTo("Test1.txt"))
	        .body("[1].fileName", equalTo("Test2.txt"))
	        .log().all();
	}
	@Test
	void fileDownload() //only works for single file
	{
	    given()

	    .when()
	        .get("http://localhost:8080/downloadFile/Test1.txt")
	    .then()
	        .statusCode(200)
	        .log().body();
	}
}
