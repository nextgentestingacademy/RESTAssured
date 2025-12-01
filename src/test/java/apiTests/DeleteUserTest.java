package apiTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DeleteUserTest extends BaseTest {

	@Test
	public void deleteUser() {
	    given()
	    .when()
	        .delete("/users/1")
	    .then()
	        .statusCode(200);
	}


}
