package apiTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetSingleProductTest extends BaseTest {

	@Test
	public void getSingleProduct() {
		given()
		.when()
			.get("/products/5")
		.then()
			.statusCode(200);
	}
	
}
