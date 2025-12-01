package apiTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetAllProductsTest extends BaseTest {

	@Test
	public void getAllProducts() {
		given()
			.queryParam("limit", 5)
		.when()
			.get("/products")
		.then()
			.statusCode(200);
	}
	
}
