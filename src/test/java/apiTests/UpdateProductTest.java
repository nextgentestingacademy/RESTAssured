package apiTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class UpdateProductTest extends BaseTest{

	@Test
	public void updateProduct() {
		given()
			.header("Content-Type","application/json")
			.body("{\"id\": 5,\"title\": \"New Men's Shoes\",\"price\": 100,\"description\": \"Sports Shoes for Runners\",\"category\": \"Footwear\",\"image\": \"https://fakestoreapi.com/img/71pWzhdJNwL._AC_UL640_QL65_ML3_t.png\"}")
		.when()
			.put("/products/5")
		.then()
			.statusCode(200);
	}
}
