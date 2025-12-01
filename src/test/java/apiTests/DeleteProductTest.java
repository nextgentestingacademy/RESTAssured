package apiTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DeleteProductTest {

	@Test
	public void deleteProduct() {
		given()
		.when()
			.delete("/products/5")
		.then()
			.statusCode(200);
	}
}
