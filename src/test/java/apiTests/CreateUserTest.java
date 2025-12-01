package apiTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CreateUserTest extends BaseTest {

    @Test
    public void createUser() {
        String body = "{ \"name\": \"Rahul\", \"username\": \"rahul17\", \"email\": \"rahul@test.com\" }";

        given()
            .header("Content-Type", "application/json")
            .body(body)
        .when()
            .post("/users")
        .then()
	        .statusCode(200)
	        .time(lessThan(2000L))
	        .header("Content-Type", "application/json; charset=utf-8")
	        .body("id", equalTo(1))
	        .body("email", containsString("@"));
    }
}
