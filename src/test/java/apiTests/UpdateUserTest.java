package apiTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class UpdateUserTest extends BaseTest {

	@Test
	public void updateUser() {
	    String body = "{ \"name\": \"Updated Name\" }";

	    given()
	        .header("Content-Type","application/json")
	        .body(body)
	    .when()
	        .put("/users/1")
	    .then()
	        .statusCode(200);
	}

}
