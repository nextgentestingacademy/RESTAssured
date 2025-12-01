package apiTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class AddNewProductTest extends BaseTest {

	@Test
	public void getSingleProduct() {
		given()
			.body("{\"id\": 0, \"title\": \"\", \"price\": 0.1, \"description\": \"string\", \"category\":\"Jackets\",\"image\": \"http://example.com\"}")
		.when()
			.post("/products")
		.then()
			.statusCode(201);
	}
	
}
